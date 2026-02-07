package me.a8kj.pinger.server.discovery;

public enum DiscoveryStatus {
    SUCCESS,
    PARTIAL_SUCCESS,
    TIMEOUT,
    UNREACHABLE,
    INVALID_PROTOCOL,
    FAILED
}