package de.ixn075.smash.character;

import de.ixn075.smash.api.ability.Abilities;
import de.ixn075.smash.config.MiniMsg;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.List;

public class CharacterManager {

    public Character MARIO;
    public Character DONKEY_KONG;
    public Character FLASH;

    public void init() {
        MARIO = new Character(0, MiniMsg.plainString("Mario", NamedTextColor.RED), List.of(Abilities.JUMP_BOOST));
        DONKEY_KONG = new Character(1, MiniMsg.plainString("Donkey Kong", NamedTextColor.GOLD), List.of(Abilities.NO_KNOCKBACK));
        FLASH = new Character(2, MiniMsg.plainString("Flash", NamedTextColor.RED), List.of(Abilities.SPEED_BOOST));
    }

    public List<Character> getCharacters() {
        return List.of(MARIO, DONKEY_KONG, FLASH);
    }

    public Component getName(int id) {
        return getCharacters().get(id).getName();
    }

    public List<Abilities> getAbilities(int id) {
        return getCharacters().get(id).getAbilities();
    }

    public void set(int id, Component component) {
        getCharacters().get(id).setName(component);
    }

    public void set(int id, List<Abilities> abilities) {
        getCharacters().get(id).setAbility(abilities);
    }
}
