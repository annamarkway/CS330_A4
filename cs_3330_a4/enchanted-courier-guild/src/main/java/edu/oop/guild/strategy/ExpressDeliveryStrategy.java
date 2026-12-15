package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

	@Override 
	public int estimateCoins(DeliveryRequest request) {
		if (request == null) {
			throw new NullPointerException();
		}
		int estimatedCoins = 14 + request.getWeightKg() * 4 + request.getDistanceLeagues() * 4;
		estimatedCoins += switch(request.getPackageType()) {
			case FOOD -> 0;
			case POTION -> 5;
			case ARTIFACT -> 17;
		};
		if (request.isFragile()) {
			estimatedCoins += 10;
		}
		return estimatedCoins;
	}
}