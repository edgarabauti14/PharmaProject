package OPSS;
import java.util.*;
/**
 * This class represents a medication with its essential details, including its name, type, available quantity, and expiration date.
 */
public class Medication {

	/**
	 * Stores the name of the medication.
	 * Example: "Paracetamol" or "Ibuprofen".
	 */
	private String name = "Ibuprofen";

	/**
	 * Describes the form or packaging of the medication (e.g., box or bottle).
	 * Example: "Box" or "Bottle".
	 */
	private String type = "Box";

	/**
	 * Represents the number of available units of the medication.
	 * Example: 50 (indicating 50 box or bottle).
	 */
	private int quantity;

	/**
	 * Stores the expiration date of the medication as a string.
	 * Example: "04/30/2025" (indicating the date when the medication expires in MM/DD/YYYY format).
	 */
	private final Date expirationDate;

	public Medication(String name, String type, int quantity, Date expirationDate) {
		this.name = name;
		this.type = type;
		this.quantity = quantity;
		this.expirationDate = expirationDate;
	}

	protected final String getMedicineName() {
		return name;
	}

	protected final String getMedicineType() {
		return type;
	}

	protected final int getMedicineQuantity() {
		return quantity;
	}
	protected boolean  setMedicineQuantity(int quantity) {
		this.quantity = quantity;
		return true;
	}

	protected final Date getExpirationDate() {
		return expirationDate;
	}

}
