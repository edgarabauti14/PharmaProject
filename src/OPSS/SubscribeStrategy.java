package OPSS;
/**
 * Template Pattern (CSE464) to simplify logic and add both Subscription and Publication events into a single Queue
 */
public final class SubscribeStrategy extends EventStrategy {

	/**
	 * Stores Patient Subscription
	 */
	private final PatientSubscription subscription;

	/**
	 * Constructor for the subscription
	 */
	public SubscribeStrategy(PatientSubscription subcription) {
		this.subscription = subcription;
	}

	/**
	 * Returns the subcription
	 */
	public PatientSubscription getSubscription() {
		return subscription;
	}

}
