package OPSS;

public class InputParser {
    private final String input;
    private String command;
    private String clientName;
    private String medName;
    private int medQuantity;
    private String medType;
    private String patientReqDate;
    private String medExpDate;

    public InputParser(String input) {
        this.input = input.toLowerCase();
    }

    public boolean parseCommands(){
        String[] commandArray = input.split(", ");
        if(commandArray[0].equals("subscribe")){
            if(commandArray.length != 6){
                return false;
            }
            command = commandArray[0];
            clientName = commandArray[1];
            medName = commandArray[2];

            String[] quantityAndType = commandArray[3].split(" ");

            if(!quantityAndType[0].matches("\\d+")){
                return false;
            }
            medQuantity = Integer.parseInt(quantityAndType[0]);
            medType = quantityAndType[1];

            if(!dateCheck(commandArray[4])){
                return false;
            }
            patientReqDate = commandArray[4];

            if(!dateCheck(commandArray[5])){
                return false;
            }
            medExpDate = commandArray[5];
            return true;
        } else if (commandArray[0].equals("publish")) {
            if(commandArray.length != 5){
                return false;
            }
            command = commandArray[0];
            clientName = commandArray[1];
            medName = commandArray[2];

            String[] quantityAndType = commandArray[3].split(" ");

            if(!quantityAndType[0].matches("\\d+")){
                return false;
            }
            medQuantity = Integer.parseInt(quantityAndType[0]);
            medType = quantityAndType[1];

            if(!dateCheck(commandArray[4])){
                return false;
            }
            patientReqDate = "Pharma does not have a req date, only patient";
            medExpDate = commandArray[4];
            return true;
        }
        return false;
    }

    private boolean dateCheck(String date){
        String[] verifyDateArray = date.split("/");
        if(verifyDateArray.length != 3){
            return false;
        }
        if (!verifyDateArray[0].matches("\\d+") ||
                !verifyDateArray[1].matches("\\d+") ||
                !verifyDateArray[2].matches("\\d+")) {
            return false;
        }

        int month = Integer.parseInt(verifyDateArray[0]);
        int day = Integer.parseInt(verifyDateArray[1]);
        int year = Integer.parseInt(verifyDateArray[2]);

        if (month < 1 || month > 12) {
            return false;
        }
        if (day < 1 || day > 31) {
            return false;
        }
        if (year < 1) {  // assuming no negative or zero years
            return false;
        }

        return true;
    }


    public String getCommand() {
        return command;
    }
    public String getClientName() {
        return clientName;
    }
    public String getMedName() {
        return medName;
    }
    public String getMedType(){
        return medType;
    }
    public int getMedQuantity() {
        return medQuantity;
    }
    public String getPatientReqDate() {
        return patientReqDate;
    }
    public String getMedExpDate() {
        return medExpDate;
    }

    public void printAllCommands(){
        System.out.println(command);
        System.out.println(clientName);
        System.out.println(medName);
        System.out.println(medQuantity);
        System.out.println(patientReqDate);
        System.out.println(medExpDate);
        System.out.println();
    }
}
