package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

/**
 * Plans deliveries for one realm. It brings the patterns together: the
 * RealmFactory supplies the courier and seal, the DeliveryCostStrategy
 * sets the price, and every plan is recorded in the GuildLog.
 */
public class DeliveryPlanner {
	
	private final RealmFactory factory;
	private final DeliveryCostStrategy strategy;
	private final GuildLog log;
	
	/**
	 * @param factory supplies the courier and seal for this planner's realm
	 * @param strategy decides how deliveries are priced
	 * @param log where finished plans are recorded
	 * @throws NullPointerException if any argument is null
	 */
	public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
		if (factory == null) {
			throw new NullPointerException();
		}
		if (strategy == null) {
			throw new NullPointerException();
		}
		if (log == null) {
			throw new NullPointerException();
		}
		this.factory = factory;
		this.strategy = strategy;
		this.log = log;
	}
	
	/**
	 * Builds a delivery plan for a request and records it in the log.
	 *
	 * @param request the delivery to plan
	 * @return the finished plan
	 * @throws NullPointerException if request is null
	 * @throws IllegalStateException if the courier cannot carry the request
	 *         (wrong realm or too heavy)
	 */
	public DeliveryPlan plan(DeliveryRequest request) {
		// Get a courier for this planner's realm.
		Creature courier = factory.createCourier();
		
		if (request == null) {
			throw new NullPointerException();
		}
		// The courier must serve the destination realm and be able to lift the package.
		if (courier.canCarry(request) != true) {
			throw new IllegalStateException("Courier cannot carry this request");
		}
		// The price depends on which strategy this planner was given.
		int priceInCoins = strategy.estimateCoins(request);
		// Build a label such as "Potion case to Sky Kingdom", then seal it in the realm's style.
		String label = request.getPackageType().label() + " to " + request.getDestinationRealm().displayName();
		String sealedLabel = factory.createSeal().apply(label);		
		DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, priceInCoins);
		// Record the plan in the guild's log.
		log.record(plan.summary());
		return plan;
	}
	
}
