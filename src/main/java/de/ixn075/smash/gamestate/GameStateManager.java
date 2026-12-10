package de.ixn075.smash.gamestate;

import de.ixn075.smash.api.gamestate.GameState;
import de.ixn075.smash.countdown.LobbyCountdown;
import de.ixn075.smash.events.GameStateChangeEvent;
import org.bukkit.Bukkit;

public class GameStateManager {

    private GameState currentState;

    public GameStateManager() {
        // ALWAYS starts with LOBBY_PHASE gamestate
        this.currentState = GameState.LOBBY_PHASE;
    }

    public GameState getCurrentState() {
        return this.currentState;
    }

    public void set(GameState gamestate) {
        // Call bukkit event when triggering method to set the gamestate
        Bukkit.getPluginManager().callEvent(new GameStateChangeEvent(gamestate));
        this.currentState = gamestate;
    }

    public void skipLobbyPhase() {
        if (currentState == GameState.LOBBY_PHASE) {
            LobbyCountdown.forceStop();
            set(GameState.INGAME_PHASE);
        }
    }
}
