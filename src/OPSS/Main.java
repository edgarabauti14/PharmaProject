package OPSS;

public class Main {
    public static void main(java.lang.String[] args) {
        Broker broker = Broker.getReference();
        Patient newPatient = new Patient("asd", broker);
        Date newDate = new Date("04/26/2025");
        Date expDate = new Date("04/26/2026");
        Medication medication = new Medication("asd", "Box", 12, newDate);

        newPatient.subscribe("asd", "box", 12, newDate, expDate);

        String msg = broker.getNotificationsToSend().poll();
        System.out.println(msg);
    }
}