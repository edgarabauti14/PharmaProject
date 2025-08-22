package OPSS;

/**
 * Packages the information about the patient's subcription request for easier access.
 */
public class PatientSubscription {

	private final String patientName;
	private final Date patientReqDate;
	private Medication medication;

	/**
	 * Constructor that defines the object
	 */
	public PatientSubscription(String patientName, Date patientReqDate, Medication medication) {
		this.patientName = patientName;
		this.patientReqDate = patientReqDate;
		this.medication = medication;
	}

	/**
	 * returns patient name
	 */
	public String getPatientName() {
		return patientName;
	}

	public Date getPatientReqDate() {
		return patientReqDate;
	}

	/**
	 * returns medication for getting the medication information
	 */
	public Medication getMedication() {
		return medication;
	}

}
