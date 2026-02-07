package me.a8kj.pinger.server.attributes;


import me.a8kj.pinger.server.attributes.motd.Motd;

import java.net.InetSocketAddress;
import java.util.Optional;

public interface ServerInfo {
    InetSocketAddress getAddress();

    Optional<ServerVersion> getVersion();

    Optional<PlayerSnapshot> getPlayers();

    Optional<Motd> getMotd();

    long getPing();
}