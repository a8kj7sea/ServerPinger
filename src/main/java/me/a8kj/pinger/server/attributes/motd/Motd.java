package me.a8kj.pinger.server.attributes.motd;

import net.kyori.adventure.text.Component;

public interface Motd {
    Component asComponent();

    String toPlainText();
    String toLegacyText();
    String toJson();
}
