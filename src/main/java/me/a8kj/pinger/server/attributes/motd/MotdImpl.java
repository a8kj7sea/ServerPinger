package me.a8kj.pinger.server.attributes.motd;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

public record MotdImpl(Component component) implements Motd {

    @Override
    public Component asComponent() {
        return component;
    }

    @Override
    public String toPlainText() {
        return PlainTextComponentSerializer.plainText().serialize(component);
    }

    @Override
    public String toLegacyText() {
        return LegacyComponentSerializer.legacySection().serialize(component);
    }

    @Override
    public String toJson() {
        return GsonComponentSerializer.gson().serialize(component);
    }
}
