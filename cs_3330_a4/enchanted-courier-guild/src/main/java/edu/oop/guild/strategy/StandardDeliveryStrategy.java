package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Standard pricing: a small base fee, charges for weight and distance,
 * and an extra fee for fragile packages.
 */
public class StandardDeliveryStrategy implements DeliveryCostStrategy {

	@Override 
	public int estimateCoins(DeliveryRequest request) {
		if (request == null) {
			throw new NullPointerException();
		}
		// Base fee, plus a charge per kilogram and per league.
		int estimatedCoins = 3 + request.getWeightKg() * 2 + request.getDistanceLeagues() * 3;
		// Fragile packages need extra care.
		if (request.isFragile()) {
			estimatedCoins += 5;
		}
		return estimatedCoins;
	}
}
