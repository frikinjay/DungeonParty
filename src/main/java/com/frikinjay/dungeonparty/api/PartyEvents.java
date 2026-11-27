package com.frikinjay.dungeonparty.api;

import com.frikinjay.dungeonparty.DungeonParty;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Listen for party changes on the server. Listeners run on the server thread right after the change is saved.
 * <pre>{@code
 * PartyEvents.listen(new PartyEvents.Listener() {
 *     public void joined(PartyInfo party, UUID player) { MyMod.welcome(player); }
 * });
 * }</pre>
 */
public final class PartyEvents {

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();

    private PartyEvents() {}

    /**
     * Every method has an empty default, so override only what you need.
     */
    public interface Listener {
        default void created(PartyInfo party) {}

        default void disbanded(PartyInfo party) {}

        default void joined(PartyInfo party, UUID player) {}

        default void left(PartyInfo party, UUID player, boolean kicked) {}

        default void roleChanged(PartyInfo party, UUID player, PartyRole role) {}

        default void changed(PartyInfo party) {}

        default void allied(PartyInfo party, UUID other, boolean allied) {}
    }

    public static void listen(Listener listener) {
        LISTENERS.add(listener);
    }

    public interface Call {
        void run(Listener l);
    }

    public static void fire(Call call) {
        for (Listener l : LISTENERS) {
            try {
                call.run(l);
            } catch (RuntimeException | LinkageError e) {
                DungeonParty.LOGGER.warn("A party listener failed: {}", e.toString());
            }
        }
    }
}
