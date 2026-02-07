package me.a8kj.pinger.server;


import me.a8kj.pinger.server.attributes.PlayerSnapshot;
import me.a8kj.pinger.server.attributes.ServerVersion;
import me.a8kj.pinger.server.attributes.motd.Motd;
import me.a8kj.pinger.server.attributes.motd.MotdImpl;
import org.geysermc.mcprotocollib.protocol.data.status.ServerStatusInfo;

public class ServerStatusResolver {

    public static ServerVersion resolveVersion(ServerStatusInfo info) {
        if (info.getVersionInfo() != null) {
            return new ServerVersion(
                    info.getVersionInfo().getVersionName(),
                    info.getVersionInfo().getProtocolVersion()
            );
        }
        return null;
    }

    public static PlayerSnapshot resolvePlayers(ServerStatusInfo info) {
        if (info.getPlayerInfo() != null) {
            return new PlayerSnapshot(
                    info.getPlayerInfo().getOnlinePlayers(),
                    info.getPlayerInfo().getMaxPlayers()
            );
        }
        return null;
    }

    public static Motd resolveMotd(ServerStatusInfo info) {
        return new MotdImpl(info.getDescription());
    }

    public static long resolvePing(long ping) {
        return ping;
    }
}

