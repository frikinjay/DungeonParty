package com.frikinjay.dungeonparty.api;

/**
 * A member's rank. Officers invite, kick members, accept join requests and manage allies; only the owner disbands the
 * party, promotes officers, changes its name and look, or hands it over.
 */
public enum PartyRole {
    MEMBER,
    OFFICER,
    OWNER;

    public boolean atLeast(PartyRole other) {
        return ordinal() >= other.ordinal();
    }
}
