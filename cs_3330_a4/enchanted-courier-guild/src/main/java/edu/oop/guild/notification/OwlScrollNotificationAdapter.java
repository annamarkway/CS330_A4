package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

public class OwlScrollNotificationAdapter implements NotificationChannel {
	
	private final LegacyOwlScroll legacyOwlScroll;
	
	public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
		if (legacyOwlScroll == null) {
			throw new NullPointerException();
		}
		this.legacyOwlScroll = legacyOwlScroll;
	}
	
	@Override
	public String send(DeliveryPlan plan) {
		if (plan == null) {
			throw new NullPointerException();
		}
		String recipient = plan.getRequest().getDestinationRealm().displayName();
		String inscription = plan.summary();
		return legacyOwlScroll.dispatchScroll(recipient, inscription);
		
	}
	
}


