package OPSS;

/**
 * ISubscriber interface defines a contract for objects that can subscribe to a specific medication. Any class implementing this interface must provide its own way of handling subscriptions.
 */
public interface ISubscriber {

	/**
	 * This method processes the subscription request by taking the medication details along with the request and expiration dates. The implementing class will define the internal logic to handle the subscription.
	 */
	public abstract boolean subscribe(String medicationName, String type, int quantity, Date requestDate, Date expirationDate);

}
