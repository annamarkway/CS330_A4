package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

/**
 * Abstract Factory: creates the matching set of objects for one realm,
 * a courier and a package seal, so the two always belong to the same realm.
 */
public interface RealmFactory {
    /** @return a new courier native to this realm */
    Creature createCourier();

    /** @return a new seal in this realm's style */
    PackageSeal createSeal();
}
