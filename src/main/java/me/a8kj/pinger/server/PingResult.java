package me.a8kj.pinger.server;

import java.util.Optional;

public record PingResult(MinecraftServerInfo server, Throwable error) {

    public static PingResult success(MinecraftServerInfo server) {
        return new PingResult(server, null);
    }

    public static PingResult failure(Throwable error) {
        return new PingResult(null, error);
    }

    public boolean isSuccess() {
        return server != null;
    }

    public Optional<MinecraftServerInfo> getServer() {
        return Optional.ofNullable(server);
    }

    public Optional<Throwable> getError() {
        return Optional.ofNullable(error);
    }
}
