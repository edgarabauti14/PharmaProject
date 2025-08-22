package OPSS;

import java.util.*;

/**
 * Represents the class that will be used to test input and output.
 */
public class Testing {
	final private Broker broker;

	public Testing() {
		this.broker = Broker.getReference();
	}

	public void processInput(String command) {
		if (command.isEmpty()) {
			return;
		}

		System.out.println(command);

		InputParser newParser = new InputParser(command);
		if(!newParser.parseCommands()){
			System.out.println("parsing stopped, wrong syntax or errors");
			return;
		}

		if(newParser.getCommand().compareToIgnoreCase("publish") == 0){
			Date medExpDate = new Date(newParser.getMedExpDate());
			PharmaCompany newPharma = new PharmaCompany(newParser.getClientName(), broker);
			newPharma.publish(newParser.getMedName(), newParser.getMedType(), newParser.getMedQuantity(), medExpDate);
			//.printAllCommands();
		}else if(newParser.getCommand().compareToIgnoreCase("subscribe") == 0){
			Date reqDate = new Date(newParser.getPatientReqDate());
			Date medExpDate = new Date(newParser.getMedExpDate());
			Patient newPatient = new Patient(newParser.getClientName(), broker);
			newPatient.subscribe(newParser.getMedName(), newParser.getMedType(), newParser.getMedQuantity(), reqDate, medExpDate);
			//newParser.printAllCommands();
		}
	}

	public List<String> getAggregatedOutput() {
		Queue<String> aggregatedOutput = broker.getNotificationsToSend();
		List<String> output = new ArrayList<String>();
		while (!aggregatedOutput.isEmpty()) {
			output.add(aggregatedOutput.remove());
		}
		return output;
	}

	/**
	 * Class for processing input and output. This class will be used for grading,
	 */
	public void reset() {
		broker.resetBroker();
	}

}
