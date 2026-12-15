package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public interface DeliveryCostStrategy {

	public abstract int estimateCoins(DeliveryRequest request);
	
}
