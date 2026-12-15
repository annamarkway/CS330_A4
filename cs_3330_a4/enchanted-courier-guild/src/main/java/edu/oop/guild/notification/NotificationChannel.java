package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

/**
 * A way to notify someone about a delivery plan. This is the target
 * interface that OwlScrollNotificationAdapter implements.
 */
public interface NotificationChannel {
	
	/**
	 * @param plan the delivery plan to announce
	 * @return a confirmation of the notification that was sent
	 */
	public abstract String send(DeliveryPlan plan);
	
}
