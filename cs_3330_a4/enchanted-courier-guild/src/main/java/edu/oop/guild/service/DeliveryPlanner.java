package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {
	
	private final RealmFactory factory;
	private final DeliveryCostStrategy strategy;
	private final GuildLog log;
	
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
	
	public DeliveryPlan plan(DeliveryRequest request) {
		Creature courier = factory.createCourier();
		
		if (request == null) {
			throw new NullPointerException();
		}
		if (courier.canCarry(request) != true) {
			throw new IllegalStateException("Courier cannot carry this request");
		}
		int priceInCoins = strategy.estimateCoins(request);
		PackageSeal seal = factory.createSeal();
		String sealedLabel = seal.apply(request.getPackageType().label());
		DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, priceInCoins);
		log.record(plan.summary());
		return plan;
	}
	
}
