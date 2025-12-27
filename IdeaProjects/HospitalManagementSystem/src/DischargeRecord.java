public class DischargeRecord {
    Patient patient; // Task 3 starts with that
    long time;

    public DischargeRecord(Patient patient) {
        this.patient = patient;
        this.time = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "Record: " + patient.name + " (Time: " + time + ")";
    }
}