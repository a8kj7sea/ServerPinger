package me.a8kj.pinger;

import me.a8kj.pinger.server.attributes.ServerInfo;
import me.a8kj.pinger.server.discovery.DiscoveryResult;
import me.a8kj.pinger.server.discovery.DiscoveryStatus;
import me.a8kj.pinger.server.discovery.ServerDiscoverer;
import me.a8kj.pinger.server.discovery.impl.ServerPinger;

import java.net.InetSocketAddress;
import java.util.concurrent.CompletableFuture;

public class ServerPingerAPI {

    public static CompletableFuture<DiscoveryResult> ping(String host, int port) {
        ServerDiscoverer pinger = new ServerPinger();
        InetSocketAddress address = new InetSocketAddress(host, port);
        CompletableFuture<DiscoveryResult> future = new CompletableFuture<>();

        pinger.fetch(address)
                .onSuccess(info -> {
                    future.complete(DiscoveryResult.of(DiscoveryStatus.SUCCESS, info, null));
                })
                .onError(throwable -> {
                    future.complete(DiscoveryResult.of(DiscoveryStatus.FAILED, null, throwable));
                });

        return future;
    }
}