package OPSS;

/**
 * Represents a patient who participates in the subscription process for a specific medication. This class implements the ISubscriber interface, providing a concrete definition of the subscription behavior.
 */
public class Patient implements ISubscriber {

	/**
	 * Stores the name of the patient
	 */
	private String name = "John Doe";
	final private Broker brokerInstance;

    public Patient(String name, Broker brokerInstance) {
        this.brokerInstance = brokerInstance;
		this.name = name;
    }


    public boolean subscribe(String medicationName, String type, int quantity, Date requestDate, Date expirationDate) {
		Medication newMed = new Medication(medicationName, type, quantity, expirationDate);
		PatientSubscription newSubscription = new PatientSubscription(this.name, requestDate, newMed);
		return brokerInstance.addSubscription(newSubscription);
	}

	public boolean notifiyPatient(String medicationName) {
		return false;
	}

	public String getPatientName() {
		return name;
	}
}
