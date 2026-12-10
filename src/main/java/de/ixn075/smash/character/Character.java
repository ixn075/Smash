package de.ixn075.smash.character;

import de.ixn075.smash.api.ability.Abilities;
import net.kyori.adventure.text.Component;

import java.util.List;

public class Character {

    private final int id;
    private Component name;
    private List<Abilities> abilities;

    Character(int id, Component name, List<Abilities> abilities) {
        this.id = id;
        this.name = name;
        this.abilities = abilities;
    }

    public int getId() {
        return id;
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

    public void setAbility(List<Abilities> abilities) {
        this.abilities = abilities;
    }
}
