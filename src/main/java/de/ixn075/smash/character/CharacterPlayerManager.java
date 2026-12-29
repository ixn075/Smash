package de.ixn075.smash.character;

import de.ixn075.smash.events.CharacterChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class CharacterPlayerManager {

    private final Map<Player, SmashCharacter> characters;

    public CharacterPlayerManager() {
        this.characters = new HashMap<>();
    }

    public SmashCharacter getCharacter(Player player) {
        return characters.get(player);
    }

    public void setCharacter(Player player, SmashCharacter smashCharacter) {
        Bukkit.getPluginManager().callEvent(new CharacterChangeEvent(player, characters.get(player), smashCharacter));
        characters.replace(player, smashCharacter);
    }

    public Map<Player, SmashCharacter> getCharacters() {
        return characters;
    }

    public void clearCharacters() {
        characters.clear();
    }
}
