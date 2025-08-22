package OPSS;

/**
 * The IPublisher interface defines a contract for entities that publish information on medication availability. Any class implementing this interface must provide its own way of handling the publication process.
 */
public interface IPublisher {

	/**
	 * This method is responsible for publishing details about a medication, including its name, type, quantity, and expiration date. The implementing class will define the internal logic to manage and distribute this information
	 */
	public abstract boolean publish(String medicationName, String type, int quantity, Date expirationDate);

}
