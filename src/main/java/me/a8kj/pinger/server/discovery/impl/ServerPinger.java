package me.a8kj.pinger.server.discovery.impl;

import lombok.RequiredArgsConstructor;

import me.a8kj.pinger.server.MinecraftServerInfo;
import me.a8kj.pinger.server.attributes.PlayerSnapshot;
import me.a8kj.pinger.server.attributes.ServerInfo;
import me.a8kj.pinger.server.attributes.ServerVersion;
import me.a8kj.pinger.server.attributes.motd.Motd;
import me.a8kj.pinger.server.attributes.motd.MotdImpl;
import me.a8kj.pinger.server.discovery.DiscoveryResult;
import me.a8kj.pinger.server.discovery.DiscoveryStatus;
import me.a8kj.pinger.server.discovery.ServerDiscoverer;
import me.a8kj.pinger.util.FutureOperation;
import org.geysermc.mcprotocollib.network.event.session.DisconnectedEvent;
import org.geysermc.mcprotocollib.network.event.session.SessionAdapter;
import org.geysermc.mcprotocollib.network.factory.ClientNetworkSessionFactory;
import org.geysermc.mcprotocollib.protocol.MinecraftConstants;
import org.geysermc.mcprotocollib.protocol.MinecraftProtocol;
import org.geysermc.mcprotocollib.protocol.data.status.ServerStatusInfo;

import java.net.InetSocketAddress;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ServerPinger implements ServerDiscoverer {


    @Override
    public FutureOperation<ServerInfo> fetch(InetSocketAddress address) {
        CompletableFuture<ServerInfo> internalFuture = new CompletableFuture<>();

        var client = ClientNetworkSessionFactory.factory()
                .setAddress(address.getHostString(), address.getPort())
                .setProtocol(new MinecraftProtocol())
                .create();

        final ServerStatusInfo[] infoRef = new ServerStatusInfo[1];
        final long[] pingRef = new long[1];

        client.setFlag(MinecraftConstants.SERVER_INFO_HANDLER_KEY, (s, info) -> infoRef[0] = info);
        client.setFlag(MinecraftConstants.SERVER_PING_TIME_HANDLER_KEY, (s, time) -> pingRef[0] = time);

        client.addListener(new SessionAdapter() {
            @Override
            public void disconnected(DisconnectedEvent event) {
                if (infoRef[0] != null) {
                    ServerInfo server = resolveServerInfo(address, infoRef[0], pingRef[0]);
                    internalFuture.complete(server);
                } else {
                    internalFuture.completeExceptionally(new RuntimeException("Incomplete server info or connection lost"));
                }
            }
        });

        client.connect();

        return FutureOperation.of(internalFuture.orTimeout(10, TimeUnit.SECONDS)
                .handle((server, ex) -> {
                    if (client.isConnected()) client.disconnect("Ping finished");

                    DiscoveryResult result;
                    if (ex == null) {
                        result = DiscoveryResult.of(DiscoveryStatus.SUCCESS, server, null);
                    } else {
                        DiscoveryStatus status = (ex instanceof TimeoutException || ex.getCause() instanceof TimeoutException)
                                ? DiscoveryStatus.TIMEOUT : DiscoveryStatus.UNREACHABLE;
                        result = DiscoveryResult.of(status, null, ex);
                    }


                    if (ex != null) {
                        if (ex instanceof CompletionException) throw (CompletionException) ex;
                        throw new CompletionException(ex);
                    }
                    return server;
                }));
    }


    private ServerInfo resolveServerInfo(InetSocketAddress address, ServerStatusInfo info, long ping) {
        ServerVersion version = (info.getVersionInfo() != null)
                ? new ServerVersion(info.getVersionInfo().getVersionName(), info.getVersionInfo().getProtocolVersion())
                : null;

        PlayerSnapshot players = (info.getPlayerInfo() != null)
                ? new PlayerSnapshot(info.getPlayerInfo().getOnlinePlayers(), info.getPlayerInfo().getMaxPlayers())
                : null;

        Motd motd = new MotdImpl(info.getDescription());

        return new MinecraftServerInfo(address, version, players, motd, ping);
    }
}
