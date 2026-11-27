package com.frikinjay.dungeonparty.api;

import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * A snapshot of a party, safe to keep: changing the party later doesn't change it.
 *
 * @param id      the party's id, stable for its whole life
 * @param name    display name
 * @param tag     short tag shown before members' names, may be empty
 * @param color   RGB colour
 * @param owner   the owner's UUID
 * @param members everyone in it with their rank
 * @param allies  ids of allied parties
 * @param enemies ids of parties marked as enemies
 * @param open    whether anyone may join without an invite
 * @param friendlyFire whether members can hurt each other
 */
public record PartyInfo(UUID id, String name, String tag, int color, @Nullable UUID owner, Map<UUID, PartyRole> members,
                        Set<UUID> allies, Set<UUID> enemies, boolean open, boolean friendlyFire) {
}
