package com.frikinjay.dungeonparty.api;

import com.frikinjay.dungeonparty.data.Party;
import com.frikinjay.dungeonparty.data.PartyStore;
import com.frikinjay.dungeonparty.server.PartyServer;
import com.frikinjay.dungeonparty.server.PartyService;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Dungeon Party's server-side door. Everything here is for the server thread and gives empty answers when no world is
 * running. Client-side data is in {@link com.frikinjay.dungeonparty.api.client.DungeonPartyClientApi}. Listen for
 * changes with {@link PartyEvents}.
 * <pre>{@code
 * if (DungeonPartyApi.sameParty(a.getUUID(), b.getUUID())) return; // no friendly damage from my turrets
 * DungeonPartyApi.partyOf(player.getUUID()).ifPresent(p -> player.sendSystemMessage(Component.literal(p.name())));
 * }</pre>
 * Check {@code isModLoaded("dungeonparty")} before touching this class when Dungeon Party is optional for you.
 */
public final class DungeonPartyApi {

    public static final int VERSION = 1;

    private DungeonPartyApi() {}

    public static boolean isRunning() {
        return PartyServer.running();
    }

    public static Optional<PartyInfo> partyOf(UUID player) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.partyOf(player);
        return p == null ? Optional.empty() : Optional.of(p.info());
    }

    public static Optional<PartyInfo> party(UUID partyId) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.party(partyId);
        return p == null ? Optional.empty() : Optional.of(p.info());
    }

    public static List<PartyInfo> parties() {
        PartyStore s = PartyServer.store();
        if (s == null) return List.of();
        List<PartyInfo> out = new ArrayList<>();
        for (Party p : s.parties()) out.add(p.info());
        return out;
    }

    public static boolean sameParty(UUID a, UUID b) {
        PartyStore s = PartyServer.store();
        if (s == null) return false;
        Party pa = s.partyOf(a);
        return pa != null && pa == s.partyOf(b);
    }

    /**
     * True for players in the same party or in allied parties.
     */
    public static boolean areAllies(UUID a, UUID b) {
        PartyStore s = PartyServer.store();
        if (s == null) return false;
        Party pa = s.partyOf(a);
        Party pb = s.partyOf(b);
        if (pa == null || pb == null) return false;
        return pa == pb || pa.allies().contains(pb.id) && pb.allies().contains(pa.id);
    }

    public static boolean areEnemies(UUID a, UUID b) {
        PartyStore s = PartyServer.store();
        if (s == null) return false;
        Party pa = s.partyOf(a);
        Party pb = s.partyOf(b);
        return pa != null && pb != null && pa != pb && (pa.enemies().contains(pb.id) || pb.enemies().contains(pa.id));
    }

    public static Optional<PartyRole> role(UUID player) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.partyOf(player);
        return p == null ? Optional.empty() : Optional.ofNullable(p.role(player));
    }

    /**
     * The last name a player was seen with, also for offline players.
     */
    public static String playerName(UUID player) {
        PartyStore s = PartyServer.store();
        return s == null ? player.toString() : s.name(player);
    }

    /**
     * Creates a party owned by a player, with the same checks as the command. Returns the message they'd get.
     */
    public static Component create(ServerPlayer owner, String name) {
        return PartyService.create(owner, name).message();
    }

    /**
     * Adds a player to a party, bypassing invites (the member limit still applies). Returns whether it worked.
     */
    public static boolean addMember(UUID partyId, UUID player) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.party(partyId);
        if (p == null) return false;
        return PartyService.addMember(PartyServer.server(), p, player, PartyServer.server().getPlayerList().getPlayer(player)).ok();
    }

    public static boolean removeMember(UUID player) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.partyOf(player);
        return p != null && PartyService.leave(PartyServer.server(), p, player, true).ok();
    }

    /**
     * Sends a message to every online member of a party.
     */
    public static void tell(UUID partyId, Component message) {
        PartyStore s = PartyServer.store();
        Party p = s == null ? null : s.party(partyId);
        if (p != null) PartyService.tell(PartyServer.server(), p, message);
    }
}
