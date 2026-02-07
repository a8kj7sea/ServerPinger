package me.a8kj.pinger.server.discovery;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import me.a8kj.pinger.server.attributes.ServerInfo;


import java.util.Optional;

@Getter
@RequiredArgsConstructor(staticName = "of")
public class DiscoveryResult {
    private final DiscoveryStatus status;
    private final ServerInfo serverInfo;
    private final Throwable cause;

    public boolean isOnline() {
        return status == DiscoveryStatus.SUCCESS || status == DiscoveryStatus.PARTIAL_SUCCESS;
    }

    public Optional<ServerInfo> getServerInfo() {
        return Optional.ofNullable(serverInfo);
    }
}
