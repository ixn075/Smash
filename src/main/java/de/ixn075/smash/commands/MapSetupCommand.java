package de.ixn075.smash.commands;

import de.ixn075.smash.SmashPlugin;
import de.ixn075.smash.api.gamestate.GameState;
import de.ixn075.smash.api.map.Map;
import de.ixn075.smash.api.map.MapSetup;
import de.ixn075.smash.config.MiniMsg;
import de.ixn075.smash.strings.Strings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import static net.kyori.adventure.text.format.NamedTextColor.*;

public class MapSetupCommand extends Command {

    public MapSetupCommand(String name, String description, String usage) {
        super(name, description, usage, List.of());
    }

    public @NotNull List<String> tabComplete(@NotNull CommandSender sender, @NotNull String label, String @NotNull [] args) {
        if (sender.hasPermission("smash.mapsetup")) {
            if (args.length == 1) {
                return Stream.of("begin", "cancel", "complete", "set").filter(a -> a.startsWith(args[0])).toList();
            }
        }
        return List.of();
    }

    /**
     * Executes the command, returning its success
     *
     * @param sender       Source object which is executing this command
     * @param commandLabel The alias of the command used
     * @param args         All arguments passed to the command, split via ' '
     * @return true if the command was successful, otherwise false
     */
    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, String @NotNull [] args) {
        setPermission("smash.mapsetup");
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Strings.ONLY_PLAYERS);
            return true;
        }
        if (!(testPermission(player))) {
            player.sendMessage(Strings.PERMISSION_REQUIRED);
            return true;
        }
        if (SmashPlugin.getPlugin().getGameStateManager().getCurrentState() != GameState.LOBBY_PHASE) {
            player.sendMessage(Strings.SETUP_MAP_NOT_AVAILABLE);
            return true;
        }
        if (args.length == 1) {
            switch (args[0].toLowerCase()) {
                case "begin" -> {
                    player.sendMessage(Strings.PREFIX.append(
                            MiniMsg.plainString("This sub command is used to start the setup of a map.", GRAY))
                    );
                    player.sendMessage(Strings.PREFIX.append(
                            MiniMsg.plainString("- begin <map-name>", GREEN))
                    );
                    return true;
                }
                case "cancel" -> {
                    final MapSetup mapSetup = SmashPlugin.getPlugin().getSetups().get(player);
                    if (mapSetup == null) {
                        player.sendActionBar(Strings.NO_SETUP_STARTED);
                        return true;
                    }
                    player.sendActionBar(Strings.PREFIX.append(
                            MiniMsg.plainString("Deleting setup '" + mapSetup.getMapName() + "'...", YELLOW))
                    );
                    mapSetup.remove();
                    player.sendActionBar(Strings.PREFIX.append(
                            MiniMsg.plainString("You cancelled the setup.", RED))
                    );
                    return true;
                }
                case "complete" -> {
                    final MapSetup mapSetup = SmashPlugin.getPlugin().getSetups().get(player);
                    if (mapSetup == null) {
                        player.sendActionBar(Strings.NO_SETUP_STARTED);
                        return true;
                    }

                    player.sendActionBar(Strings.PREFIX.append(MiniMsg.plainString("Checking conditions...", YELLOW)));
                    if (mapSetup.getLocations().size() < 2) {
                        player.sendMessage(Strings.PREFIX.append(
                                MiniMsg.plainString("Not enough spawn positions set!", RED)));
                        return true;
                    }

                    final Map map = mapSetup.finish();
                    if (map == null) {
                        player.sendActionBar(Strings.PREFIX.append(MiniMsg.plainString("Error while caching map, cancelling.", RED)));
                        return true;
                    }
                    player.sendActionBar(Strings.PREFIX.append(MiniMsg.plainString("Trying to save map...", YELLOW)));
                    try {
                        map.save();
                        return true;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                case "set" -> {
                    final MapSetup mapSetup = SmashPlugin.getPlugin().getSetups().get(player);
                    if (mapSetup == null) {
                        player.sendActionBar(Strings.NO_SETUP_STARTED);
                        return true;
                    }
                    mapSetup.addLocation();
                    player.sendActionBar(Strings.PREFIX.append(MiniMsg.plainString("Spawn location set.", GREEN)));
                    return true;
                }
                default -> player.sendActionBar(Strings.UNKNOWN_COMMAND.replaceText(
                        builder -> builder.matchLiteral("$command").replacement(args[0])));
            }
        } else if (args.length == 2) {
            if (args[0].equalsIgnoreCase("begin")) {
                // mapsetup begin[0] name[1]
                final String mapName = args[1];
                final MapSetup mapSetup = new MapSetup(player, mapName);

                player.sendActionBar(Strings.SETUP_STARTED_SUCCESS.replaceText(
                        builder -> builder.matchLiteral("$name").replacement(mapName)));
            } else {
                player.sendActionBar(Strings.UNKNOWN_COMMAND.replaceText(
                        builder -> builder.matchLiteral("$command").replacement(args[0])));
            }
            return true;
        } else {
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("Use following arguments:", GRAY)));
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString(" ")));
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("begin <map-name>", GREEN)));
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("cancel", GREEN)));
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("complete", GREEN)));
            player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("set", GREEN)));
            return true;
        }
        return false;
    }
}
