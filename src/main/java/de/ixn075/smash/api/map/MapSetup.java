package de.ixn075.smash.api.map;

import de.ixn075.smash.SmashPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is used to create a setup session with the given player online on the server.
 * If the player leaves the server while the session is still running, the setup will be terminated and deleted.
 *
 * @since 1.0
 */
public class MapSetup {

    private final Player player;
    private final String mapName;
    private final List<Location> locations;

    public MapSetup(Player player, String mapName) {
        this.player = player;
        this.mapName = mapName;
        this.locations = new ArrayList<>();
        SmashPlugin.getPlugin().getSetups().put(player, this);
    }

    public void remove() {
        SmashPlugin.getPlugin().getSetups().remove(player);
    }

    public Map finish() {
        if (locations.isEmpty()) {
            return null;
        }
        remove();
        return new Map(mapName);
    }

    public Player getPlayer() {
        return player;
    }

    public String getMapName() {
        return mapName;
    }

    public List<Location> getLocations() {
        return locations;
    }

    public void addLocation() {
        for (Location location : locations) {
            if (location != null) {
                locations.add(location);
            }
        }
    }

    public int locationSize() {
        return locations.size();
    }
}
