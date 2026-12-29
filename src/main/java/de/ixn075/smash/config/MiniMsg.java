package de.ixn075.smash.config;

import de.ixn075.smash.SmashPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.configuration.file.FileConfiguration;
import org.jspecify.annotations.NonNull;

import java.util.List;

public abstract class MiniMsg {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.builder().build();
    private static final FileConfiguration CONFIG = SmashPlugin.getPlugin().getFileConfiguration();

    public static @NonNull Component string(String path) {
        String string = CONFIG.getString(path);
        assert string != null;
        return plainString(string);
    }

    public static int integer(String path) {
        return CONFIG.getInt(path);
    }

    public static <R extends String> @NonNull Component plainString(R string) {
        return MINI_MESSAGE.deserialize(string);
    }

    public static <R extends String> @NonNull Component plainString(R string, NamedTextColor color) {
        return plainString(string).color(color);
    }

    public static List<?> list(String path) {
        return CONFIG.getList(path);
    }
}
