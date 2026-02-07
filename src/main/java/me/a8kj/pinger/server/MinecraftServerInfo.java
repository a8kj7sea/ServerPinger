package me.a8kj.pinger.server;


import me.a8kj.pinger.server.attributes.PlayerSnapshot;
import me.a8kj.pinger.server.attributes.ServerInfo;
import me.a8kj.pinger.server.attributes.ServerVersion;
import me.a8kj.pinger.server.attributes.motd.Motd;

import java.net.InetSocketAddress;
import java.util.Optional;

public record MinecraftServerInfo(
        InetSocketAddress address,
        ServerVersion version,
        PlayerSnapshot players,
        Motd motd,
        long ping
) implements ServerInfo {

    @Override
    public InetSocketAddress getAddress() {
        return address;
    }

    @Override
    public Optional<ServerVersion> getVersion() {
        return Optional.ofNullable(version);
    }

    @Override
    public Optional<PlayerSnapshot> getPlayers() {
        return Optional.ofNullable(players);
    }

    @Override
    public Optional<Motd> getMotd() {
        return Optional.ofNullable(motd);
    }

    @Override
    public long getPing() {
        return ping;
    }
}