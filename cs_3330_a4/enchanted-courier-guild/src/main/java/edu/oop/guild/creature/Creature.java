package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;
import java.util.Objects;

/**
 * A magical courier that carries packages within its home realm.
 * Each realm has its own creature, created by that realm's RealmFactory.
 */
public interface Creature {
    /** @return the creature's name, used in delivery summaries */
    String name();

    /** @return the heaviest load, in kilograms, this creature can carry */
    int carryingCapacityKg();

    /** @return the realm this creature lives in and delivers to */
    RealmType nativeRealm();

    /**
     * Checks whether this creature can take a delivery: the destination
     * must be its native realm and the weight must be within its capacity.
     *
     * @param request the delivery to check
     * @return true if this creature can carry the request
     * @throws NullPointerException if request is null
     */
    default boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return request.getDestinationRealm() == nativeRealm()
                && request.getWeightKg() <= carryingCapacityKg();
    }
}