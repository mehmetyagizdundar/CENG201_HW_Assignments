public class TreatmentRequest {
    int patientId; // Task 2 
    long arrivalTime;
    boolean isPriority; // Priority status for emergency cases

    public TreatmentRequest(int patientId, boolean isPriority) {
        this.patientId = patientId;
        this.isPriority = isPriority;
        this.arrivalTime = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        String status = isPriority ? "[PRIORITY]" : "[Normal]";
        return "Request ID: " + patientId + " " + status + " Time: " + arrivalTime;
    }
}