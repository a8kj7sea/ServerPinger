package me.a8kj.pinger.server.discovery;



import me.a8kj.pinger.server.attributes.ServerInfo;
import me.a8kj.pinger.util.FutureOperation;

import java.net.InetSocketAddress;

public interface ServerDiscoverer {
    FutureOperation<ServerInfo> fetch(InetSocketAddress address);
}