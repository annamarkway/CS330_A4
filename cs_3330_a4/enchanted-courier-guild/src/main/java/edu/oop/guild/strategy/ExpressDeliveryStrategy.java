package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Express pricing: a high base fee and a higher charge per league for
 * speed, plus a larger fragile surcharge. Package type does not change
 * the price.
 */
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

	@Override 
	public int estimateCoins(DeliveryRequest request) {
		if (request == null) {
			throw new NullPointerException();
		}
		// Base fee, plus a charge per kilogram and per league.
		int estimatedCoins = 25 + request.getWeightKg() * 2 + request.getDistanceLeagues() * 4;
		// Rushing a fragile package costs extra.
		if (request.isFragile()) {
			estimatedCoins += 10;
		}
		return estimatedCoins;
	}
}