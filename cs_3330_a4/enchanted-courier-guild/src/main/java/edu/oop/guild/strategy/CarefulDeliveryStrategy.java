package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Careful-handling pricing: higher base fee and higher weight and
 * distance rates than standard, plus a surcharge for potions and artifacts.
 */
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {

	@Override 
	public int estimateCoins(DeliveryRequest request) {
		if (request == null) {
			throw new NullPointerException();
		}
		// Base fee, plus a charge per kilogram and per league.
		int estimatedCoins = 12 + request.getWeightKg() * 4 + request.getDistanceLeagues() * 4;
		// Potions and artifacts cost extra to handle.
		estimatedCoins += switch(request.getPackageType()) {
			case FOOD -> 0;
			case POTION -> 5;
			case ARTIFACT -> 17;
		};
		return estimatedCoins;
	}
}