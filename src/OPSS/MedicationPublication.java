package OPSS;

/**
 * Packages the information about the medication for easier access.
 */
public class MedicationPublication {

	private String company;
	private Medication medication;
	public MedicationPublication(String company, Medication medication) {
		this.company = company;
		this.medication = medication;
	}

	/**
	 * Modifies quantity after has been sent the notidication of availability
	 */
	public void setQuantity(int quantity) {
		medication.setMedicineQuantity(quantity);
	}

	public String getCompany() {
		return company;
	}

	public Medication getMedication() {
		return medication;
	}

}
