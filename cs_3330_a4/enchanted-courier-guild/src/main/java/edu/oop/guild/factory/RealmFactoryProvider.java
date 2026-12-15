package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;
import java.util.Objects;

/**
 * Picks the right RealmFactory for a realm, so callers don't need to
 * know about the concrete factory classes.
 */
public class RealmFactoryProvider {
    /**
     * @param realmType the realm to get a factory for
     * @return the factory for that realm
     * @throws NullPointerException if realmType is null
     */
    public RealmFactory forRealm(RealmType realmType) {
        Objects.requireNonNull(realmType, "realmType must not be null");
        // The switch covers every RealmType, so adding a realm forces a new case here.
        return switch (realmType) {
            case SKY -> new SkyRealmFactory();
            case UNDERGROUND -> new UndergroundRealmFactory();
        };
    }
}
