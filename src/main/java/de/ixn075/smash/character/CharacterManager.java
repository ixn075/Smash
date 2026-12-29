package de.ixn075.smash.character;

import de.ixn075.smash.api.ability.Abilities;
import de.ixn075.smash.config.MiniMsg;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.List;

public class CharacterManager {

    public SmashCharacter MARIO;
    public SmashCharacter DONKEY_KONG;
    public SmashCharacter FLASH;

    public void init() {
        MARIO = new SmashCharacter(0, MiniMsg.plainString("Mario", NamedTextColor.RED), Abilities.JUMP_BOOST);
        DONKEY_KONG = new SmashCharacter(1, MiniMsg.plainString("Donkey Kong", NamedTextColor.GOLD),Abilities.NO_KNOCKBACK);
        FLASH = new SmashCharacter(2, MiniMsg.plainString("Flash", NamedTextColor.RED), Abilities.SPEED_BOOST);
    }

    public List<SmashCharacter> getCharacters() {
        return List.of(MARIO, DONKEY_KONG, FLASH);
    }

    public SmashCharacter getCharacter(int id) {
        for (SmashCharacter smashCharacter : getCharacters()) {
            if (smashCharacter.getId() == id) {
                return smashCharacter;
            }
        }
        return null;
    }

    public SmashCharacter getCharacter(Component name) {
        for (SmashCharacter smashCharacter : getCharacters()) {
            if (smashCharacter.getName().equals(name)) {
                return smashCharacter;
            }
        }
        return null;
    }
}
