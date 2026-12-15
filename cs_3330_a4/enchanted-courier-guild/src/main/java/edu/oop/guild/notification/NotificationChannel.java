package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

public interface NotificationChannel {
	
	public abstract String send(DeliveryPlan plan);
	
}
