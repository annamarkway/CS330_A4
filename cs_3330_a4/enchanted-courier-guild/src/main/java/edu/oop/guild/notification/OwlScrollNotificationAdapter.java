package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

/**
 * Adapter: lets LegacyOwlScroll be used as a NotificationChannel by
 * turning a DeliveryPlan into the recipient and inscription the old
 * service expects.
 */
public class OwlScrollNotificationAdapter implements NotificationChannel {
	
	// The legacy service that calls are forwarded to.
	private final LegacyOwlScroll legacyOwlScroll;
	
	/**
	 * @param legacyOwlScroll the legacy service to wrap
	 * @throws NullPointerException if legacyOwlScroll is null
	 */
	public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
		if (legacyOwlScroll == null) {
			throw new NullPointerException();
		}
		this.legacyOwlScroll = legacyOwlScroll;
	}
	
	/**
	 * Sends the plan's summary by owl scroll to its destination realm.
	 *
	 * @param plan the delivery plan to announce
	 * @return the legacy service's confirmation
	 * @throws NullPointerException if plan is null
	 */
	@Override
	public String send(DeliveryPlan plan) {
		if (plan == null) {
			throw new NullPointerException();
		}
		// Translate the plan into the legacy service's arguments.
		String recipient = plan.getRequest().getDestinationRealm().displayName();
		String inscription = plan.summary();
		return legacyOwlScroll.dispatchScroll(recipient, inscription);
		
	}
	
}


