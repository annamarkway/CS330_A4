package edu.oop.guild.model;

import java.util.Objects;

/**
 * A customer's request to ship one package. Immutable; the constructor
 * rejects missing or invalid values.
 */
public class DeliveryRequest {
    private final PackageType packageType;
    private final int weightKg;
    private final int distanceLeagues;
    private final RealmType destinationRealm;
    private final boolean fragile;

    /**
     * @param packageType what kind of package is being sent
     * @param weightKg the package weight in kilograms; must be positive
     * @param distanceLeagues how far it travels, in leagues; must be positive
     * @param destinationRealm the realm the package is going to
     * @param fragile whether the package needs careful handling
     * @throws NullPointerException if packageType or destinationRealm is null
     * @throws IllegalArgumentException if weightKg or distanceLeagues is not positive
     */
    public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues,
                           RealmType destinationRealm, boolean fragile) {
        this.packageType = Objects.requireNonNull(packageType, "packageType must not be null");
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weightKg must be positive");
        }
        if (distanceLeagues <= 0) {
            throw new IllegalArgumentException("distanceLeagues must be positive");
        }
        this.destinationRealm = Objects.requireNonNull(destinationRealm, "destinationRealm must not be null");
        this.weightKg = weightKg;
        this.distanceLeagues = distanceLeagues;
        this.fragile = fragile;
    }

    /** @return the kind of package */
    public PackageType getPackageType() {
        return packageType;
    }

    /** @return the package weight in kilograms */
    public int getWeightKg() {
        return weightKg;
    }

    /** @return the delivery distance in leagues */
    public int getDistanceLeagues() {
        return distanceLeagues;
    }

    /** @return the realm the package is going to */
    public RealmType getDestinationRealm() {
        return destinationRealm;
    }

    /** @return true if the package is fragile */
    public boolean isFragile() {
        return fragile;
    }
}