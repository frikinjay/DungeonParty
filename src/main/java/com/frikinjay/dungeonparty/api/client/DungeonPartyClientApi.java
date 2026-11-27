package com.frikinjay.dungeonparty.api.client;

import com.frikinjay.dungeonparty.api.PartyRole;
import com.frikinjay.dungeonparty.client.PartyClient;
import com.frikinjay.dungeonparty.client.screen.PartyScreen;
import com.frikinjay.dungeonparty.network.Payloads;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Dungeon Party's client-side door: what the server told this player about their party. Client thread only; empty
 * while the server doesn't run Dungeon Party.
 */
public final class DungeonPartyClientApi {

    private DungeonPartyClientApi() {}

    /**
     * A member as this client knows them.
     */
    public record Member(UUID id, String name, PartyRole role, boolean online) {}

    /**
     * A member's last reported health and place; position only when the party shares locations.
     */
    public record Status(UUID id, float health, float maxHealth, String dimension, boolean located, double x, double y, double z) {}

    public static boolean serverHasDungeonParty() {
        return PartyClient.serverHasMod();
    }

    public static boolean inParty() {
        return PartyClient.inParty();
    }

    public static Optional<UUID> partyId() {
        return inParty() ? Optional.of(PartyClient.state().id()) : Optional.empty();
    }

    public static Optional<String> partyName() {
        return inParty() ? Optional.of(PartyClient.state().name()) : Optional.empty();
    }

    public static int partyColor() {
        return inParty() ? PartyClient.state().color() : 0xFFFFFF;
    }

    public static List<Member> members() {
        if (!inParty()) return List.of();
        List<Member> out = new ArrayList<>();
        for (Payloads.Member m : PartyClient.state().members()) {
            out.add(new Member(m.id(), m.name(), PartyRole.values()[Math.max(0, Math.min(2, m.role()))], m.online()));
        }
        return out;
    }

    public static boolean isPartyMember(UUID player) {
        return PartyClient.isMate(player);
    }

    @Nullable
    public static Status status(UUID player) {
        Payloads.Live l = PartyClient.live(player);
        return l == null ? null : new Status(l.id(), l.health(), l.maxHealth(), l.dimension().toString(), l.located(), l.x(), l.y(), l.z());
    }

    public static void openScreen() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.gui.setScreen(new PartyScreen(mc.gui.screen()));
    }
}
