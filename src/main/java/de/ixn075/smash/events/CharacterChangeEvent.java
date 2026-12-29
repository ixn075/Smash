package de.ixn075.smash.events;

import de.ixn075.smash.character.SmashCharacter;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class CharacterChangeEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();
    private final Player player;
    private final SmashCharacter smashCharacterBefore;
    private final SmashCharacter smashCharacterAfter;

    protected boolean cancelled = false;

    public CharacterChangeEvent(Player player, SmashCharacter smashCharacterBefore, SmashCharacter smashCharacterAfter) {
        this.player = player;
        this.smashCharacterBefore = smashCharacterBefore;
        this.smashCharacterAfter = smashCharacterAfter;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Player getPlayer() {
        return player;
    }

    public SmashCharacter getCharacterBefore() {
        return smashCharacterBefore;
    }

    public SmashCharacter getCharacterAfter() {
        return smashCharacterAfter;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    /**
     * Gets the cancellation state of this event. A cancelled event will not
     * be executed in the server, but will still pass to other plugins
     *
     * @return {@code true} if this event is cancelled
     */
    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    /**
     * Sets the cancellation state of this event. A cancelled event will not
     * be executed in the server, but will still pass to other plugins.
     *
     * @param cancel {@code true} if you wish to cancel this event
     */
    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
