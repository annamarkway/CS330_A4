package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

	@Override 
	public int estimateCoins(DeliveryRequest request) {
		if (request == null) {
			throw new NullPointerException();
		}
		int estimatedCoins = 7 + request.getWeightKg() * 2 + request.getDistanceLeagues() * 2;
		estimatedCoins += switch(request.getPackageType()) {
			case FOOD -> 0;
			case POTION -> 5;
			case ARTIFACT -> 17;
		};
		if (request.isFragile()) {
			estimatedCoins += 5;
		}
		return estimatedCoins;
	}
}
