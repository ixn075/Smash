package de.ixn075.smash.character;

import de.ixn075.smash.api.ability.Abilities;
import net.kyori.adventure.text.Component;

import java.util.List;

public class SmashCharacter {

    private int id;
    private Component name;
    private List<Abilities> abilities;

    SmashCharacter(int id, Component name, Abilities... abilities) {
        this.id = id;
        this.name = name;
        this.abilities = List.of(abilities);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Component getName() {
        return name;
    }

    public void setName(Component name) {
        this.name = name;
    }

    public List<Abilities> getAbilities() {
        return abilities;
    }

    public void setAbilities(Abilities... abilities) {
        this.abilities = List.of(abilities);
    }
}
