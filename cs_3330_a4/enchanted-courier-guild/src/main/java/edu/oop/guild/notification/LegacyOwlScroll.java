package edu.oop.guild.notification;

/**
 * An older owl post service. Its method takes a recipient and an
 * inscription rather than a DeliveryPlan, so the rest of the system
 * reaches it through OwlScrollNotificationAdapter.
 */
public class LegacyOwlScroll {
	
	/**
	 * Sends a scroll by owl.
	 *
	 * @param recipient who the scroll is for; must not be null or blank
	 * @param inscription the message to send; must not be null or blank
	 * @return a confirmation of what was sent
	 * @throws IllegalArgumentException if either argument is null or blank
	 */
	public String dispatchScroll(String recipient, String inscription) {
		if (recipient == null || recipient.isBlank() || inscription == null || inscription.isBlank()) {
			throw new IllegalArgumentException();
		}
		return "Owl scroll sent to " + recipient + ": " + inscription;
	}
	
}
