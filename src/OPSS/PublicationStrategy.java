package OPSS;

/**
 * Template Pattern (CSE464) to simplify logic and add both Subscription and Publication events into a single Queue
 */
public final class PublicationStrategy extends EventStrategy {

	private final MedicationPublication publication;

	public PublicationStrategy(MedicationPublication publication) {
		this.publication = publication;
	}

	public MedicationPublication getPublication() {
		return publication;
	}

}
