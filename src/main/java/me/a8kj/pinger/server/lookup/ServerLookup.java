package me.a8kj.pinger.server.lookup;

import me.a8kj.pinger.server.ServerAddress;

import java.net.InetAddress;
import java.util.Optional;

public interface ServerLookup {

    Optional<ServerAddress> lookup(String hostname);
}
