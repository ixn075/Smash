package de.ixn075.smash.api.ability;

public enum Abilities {

    STAMP_ATTACK("Stamp Attack"),
    BOW_ATTACK("Bow Attack"),
    NO_KNOCKBACK("No knockback"),
    SPEED_EFFECT("Speed"),
    SPEED_BOOST("Speed II"),
    JUMP_BOOST("Jump Boost");

    private final String name;

    Abilities(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
