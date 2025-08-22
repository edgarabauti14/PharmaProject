package OPSS;

/**
 * This class represents a pharmaceutical company that manufactures or supplies medications. This class implements the IPublisher interface, meaning it provides a concrete definition of the publishing process for medication availability.
 */
public class PharmaCompany implements IPublisher {
	/**
	 * Stores the name of the pharmacy
	 */
	private final String name;
	private final Broker brokerInstance;

	/**
	 * Instantiates the Pharma object witha name and its assigned broker
	 */
	public PharmaCompany(String name, Broker brokerInstance) {
		this.name = name;
		this.brokerInstance = brokerInstance;
	}

	/**
	 * Allows Pharma to publish a medication. This requires a medication name, type of medication, quantity, and expiration date.
	 */
	public boolean publish(String medicationName,  String type, int quantity, Date expirationDate) {
		Medication newMed = new Medication(medicationName, type, quantity, expirationDate);
		MedicationPublication newPub = new MedicationPublication(this.name, newMed);
		return brokerInstance.addPublication(newPub);
	}

}
