package OPSS;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Broker singleton class that manages subscribers and publishers
 */
public final class Broker {

	// Attributes
	/**
	 * Singleton attribute for the broker class
	 */
	private static Broker brokerInstance;

	/**
	 * Stores the subscriptions from pateints
	 */
	private ArrayList<PatientSubscription> subscriptionsList;

	/**
	 * Stores the medication list from pharmas
	 */
	private ArrayList<MedicationPublication> publicationsList;

	/**
	 * Stores the notifications to be sent 
	 */
	private Queue<String> notificationsToSend;

	/**
	 * Queue to handle events FIFO
	 */
	private Queue<EventStrategy> eventQueue;

	private Broker broker;

	// Methods

	/**
	 * Cosntructor for broker class
	 */
    private Broker() {
		subscriptionsList = new ArrayList<>();
		publicationsList = new ArrayList<>();
		notificationsToSend = new LinkedList<>();
		eventQueue = new LinkedList<>();
	}

	/**
	 * Returns reference for broker
	 */
	public static Broker getReference() {
		if(brokerInstance == null) {
			brokerInstance = new Broker();
		}
		return brokerInstance;
	}

	/**
	 * process input sent by tester
	 */
	public boolean processTestingInput() {
		return false;
	}

	public boolean processEvents() {
		while(!eventQueue.isEmpty()) {
			EventStrategy eventStrategy = eventQueue.poll();
			if(eventStrategy instanceof SubscribeStrategy) {
				processSubscription(((SubscribeStrategy) eventStrategy).getSubscription());
			} else if (eventStrategy instanceof PublicationStrategy) {
				processPublication(((PublicationStrategy) eventStrategy).getPublication());
			}
		}
		return false;
	}

	public boolean addSubscription(PatientSubscription sub) {
		eventQueue.add(new SubscribeStrategy(sub));
		return processEvents();
	}

	public boolean addPublication(MedicationPublication pub) {
		eventQueue.add(new PublicationStrategy(pub));
		return processEvents();
	}

	private boolean processPublication(MedicationPublication pub) {
		return publicationsList.add(pub);
	}

	private boolean processSubscription(PatientSubscription sub) {
		boolean hasMatch = false;
		MedicationPublication match = null;
		for(MedicationPublication currentPub : publicationsList) {
			if(medicationMatches(sub.getMedication(), currentPub.getMedication())) {
				match = currentPub;
				hasMatch = true;
				break;
			}
		}
		if(hasMatch) {
			match.setQuantity((match.getMedication().getMedicineQuantity() - sub.getMedication().getMedicineQuantity()));
			if(match.getMedication().getMedicineQuantity() == 0) {
				subscriptionsList.remove(match);
			}
			return sendNotification(sub, match);
		}else{
			return cancelPatientSusbcription(sub);
		}
	}

	/**
	 * Cancels patient subcription
	 */
	private boolean cancelPatientSusbcription(PatientSubscription sub) {
		subscriptionsList.remove(sub);
		String cancelNotification = String.format("%s is notified that the subscription of %d %s of %s with the expiration date of %s is canceled.",
				sub.getPatientName(), sub.getMedication().getMedicineQuantity(), sub.getMedication().getMedicineType(),
				sub.getMedication().getMedicineName(), sub.getMedication().getExpirationDate().getDate());
		notificationsToSend.add(cancelNotification);
		return false;
	}

	/**
	 * Checks if the medication matches
	 */
	private boolean medicationMatches(Medication patientMed, Medication pubMed) {
		return patientMed.getMedicineName().equals(pubMed.getMedicineName()) &&
				patientMed.getMedicineQuantity() <= pubMed.getMedicineQuantity() &&
				patientMed.getMedicineType().equals(pubMed.getMedicineType()) &&
				patientMed.getExpirationDate().isAfter(pubMed.getExpirationDate());
	}

	/**
	 * makes the notification and stores it to be sent
	 */
	private boolean sendNotification(PatientSubscription sub, MedicationPublication match) {
		subscriptionsList.remove(sub);
		String successMAtchNotification = String.format("%s notified of the availability of %d %s of %s from %s with the expiration date of %s.",
				sub.getPatientName(), sub.getMedication().getMedicineQuantity(), sub.getMedication().getMedicineType(), sub.getMedication().getMedicineName(), match.getCompany(), match.getMedication().getExpirationDate().getDate());
		notificationsToSend.add(successMAtchNotification);
		return false;
	}

	public Queue<String> getNotificationsToSend() {
		return notificationsToSend;
	}

	public boolean resetBroker() {
		subscriptionsList.clear();
		publicationsList.clear();
		notificationsToSend.clear();
		eventQueue.clear();
		return true;
	}

}
