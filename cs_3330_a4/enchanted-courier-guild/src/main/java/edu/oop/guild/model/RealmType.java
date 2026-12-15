package edu.oop.guild.model;

/** The realms the guild delivers to, each with a display name. */
public enum RealmType {
    SKY("Sky Kingdom"),
    UNDERGROUND("Underground Market");

    private final String displayName;

    RealmType(String displayName) {
        this.displayName = displayName;
    }

    /** @return the realm's display name, e.g. "Sky Kingdom" */
    public String displayName() {
        return displayName;
    }
}