package me.a8kj.pinger.server;

import java.net.InetAddress;

public record ServerAddress(InetAddress address, int port) {}

