package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/**
 * Strategy for pricing a delivery. DeliveryPlanner is given one of these,
 * so the pricing rules can change without changing the planner.
 */
public interface DeliveryCostStrategy {

	/**
	 * @param request the delivery to price
	 * @return the price in coins
	 * @throws NullPointerException if request is null
	 */
	public abstract int estimateCoins(DeliveryRequest request);
	
}
