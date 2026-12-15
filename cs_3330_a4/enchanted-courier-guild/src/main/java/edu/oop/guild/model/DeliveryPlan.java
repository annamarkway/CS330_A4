package edu.oop.guild.model;

import edu.oop.guild.creature.Creature;
import java.util.Objects;

/**
 * The result of planning a delivery: the request, the courier assigned
 * to it, the sealed package label and the price. Immutable.
 */
public class DeliveryPlan {
    private final DeliveryRequest request;
    private final Creature courier;
    private final String sealedLabel;
    private final int priceInCoins;

    /**
     * @param request the delivery being planned
     * @param courier the creature that will carry it
     * @param sealedLabel the package label with the realm's seal applied
     * @param priceInCoins the cost of the delivery
     * @throws NullPointerException if request, courier or sealedLabel is null
     * @throws IllegalArgumentException if priceInCoins is negative
     */
    public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins) {
        this.request = Objects.requireNonNull(request, "request must not be null");
        this.courier = Objects.requireNonNull(courier, "courier must not be null");
        this.sealedLabel = Objects.requireNonNull(sealedLabel, "sealedLabel must not be null");
        if (priceInCoins < 0) {
            throw new IllegalArgumentException("priceInCoins must not be negative");
        }
        this.priceInCoins = priceInCoins;
    }

    /** @return the delivery request this plan is for */
    public DeliveryRequest getRequest() {
        return request;
    }

    /** @return the creature assigned to carry the package */
    public Creature getCourier() {
        return courier;
    }

    /** @return the package label with its seal applied */
    public String getSealedLabel() {
        return sealedLabel;
    }

    /** @return the price of the delivery in coins */
    public int getPriceInCoins() {
        return priceInCoins;
    }

    /**
     * @return a one-line description of the plan, in the form
     *         "<courier> delivers <sealed label> for <price> coins"
     */
    public String summary() {
        return courier.name() + " delivers " + sealedLabel + " for " + priceInCoins + " coins";
    }
}