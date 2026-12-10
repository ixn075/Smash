package de.ixn075.smash.listeners;

import de.ixn075.smash.SmashPlugin;
import de.ixn075.smash.api.inventory.SmashInventory;
import de.ixn075.smash.api.item.Skull;
import de.ixn075.smash.character.Character;
import de.ixn075.smash.character.CharacterManager;
import de.ixn075.smash.config.MiniMsg;
import de.ixn075.smash.strings.Strings;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class PlayerInteractListener implements Listener {

    @EventHandler
    void on(@NotNull PlayerInteractEvent e) {
        if (!e.getAction().equals(Action.RIGHT_CLICK_AIR)) {
            e.setCancelled(true);
            return;
        }
        Player player = e.getPlayer();
        FileConfiguration config = SmashPlugin.getPlugin().getFileConfiguration();
        CharacterManager cm = SmashPlugin.getPlugin().getCharacterManager();

        switch (e.getMaterial()) {
            case CHEST -> {
                List<ItemStack> items = new ArrayList<>();
                for (Character character : cm.getCharacters()) {
                    items.add(new Skull(1, character.getName()).build());
                }
//                new SmashInventory(Strings.CHARACTER_SELECTION, player).edit(editor -> {
//                    for (int i = 0; i < items.size(); i++) {
//                        editor.set(i, items.get(i));
//                    }
//                }).then(player::openInventory);
                SmashInventory chestInv = new SmashInventory(Strings.CHARACTER_SELECTION, player, 1);
                for (ItemStack item : items) {
                    chestInv.add(item);
                }
                chestInv.open();
                e.setCancelled(true);
            }
            case MAP -> {
                List<?> readMaps = config.getList("maps");
                if (readMaps == null) {
                    player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("No maps found in configuration file.", NamedTextColor.RED)));
                    return;
                }
                if (readMaps.isEmpty()) {
                    player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("There are no maps configured.", NamedTextColor.RED)));
                    player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("Create maps with /mapsetup start.", NamedTextColor.YELLOW)));
                    e.setCancelled(true);
                    return;
                }

                for (Object map : readMaps) {
                    player.sendMessage(Strings.PREFIX.append(MiniMsg.plainString("Map: " + map.toString(), NamedTextColor.YELLOW)));
                }

//                new GameInventory(Strings.MAPS_SELECTION).edit(editor -> {
//                    for (Object map : readMaps) {
//                        Location location = (Location) map;
//
//                    }
//                    readMaps.getValues(false).forEach((key, value) -> {
//                        editor.add(new Item(Material.PAPER, 1, MiniMsg.plainString(key, GREEN)).build());
//                    });
//                    e.setCancelled(true);
//                }).accept(player::openInventory);
                e.setCancelled(true);
            }
            default -> e.setCancelled(true);
        }
    }
}
