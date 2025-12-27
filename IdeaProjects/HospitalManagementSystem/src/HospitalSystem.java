import java.util.HashMap;
import java.util.Map;
//Task 4 is all of hospitalsystem.
public class HospitalSystem {

    PatientList patientList;
    TreatmentQueue treatmentQueue;
    DischargeStack dischargeStack;

    Map<Integer, Patient> patientMap;

    public HospitalSystem() {
        this.patientList = new PatientList();
        this.treatmentQueue = new TreatmentQueue();
        this.dischargeStack = new DischargeStack();
        this.patientMap = new HashMap<>();
    }

    // Register Patient
    public void addPatient(Patient p) {
        patientList.addPatient(p);      // Add to List
        patientMap.put(p.id, p);        // Add to HashMap
    }

    // 2. Add Treatment Request
    public void addTreatmentRequest(int id, boolean isPriority) {
        if (patientMap.containsKey(id)) {
            // Add to queue with priority flag
            treatmentQueue.enqueue(new TreatmentRequest(id, isPriority));
        } else {
            System.out.println("Error: Patient ID " + id + " not founddd");
        }
    }

    // Quee to Stack
    public void processNextPatient() {
        TreatmentRequest req = treatmentQueue.dequeue();

        if (req != null) {
            Patient p = patientMap.get(req.patientId);

            // Remove from active records
            patientList.removePatient(req.patientId);
            patientMap.remove(req.patientId);

            // Add to archive (Stack)
            dischargeStack.push(new DischargeRecord(p));
            System.out.println("Processed & Discharged: " + p.name);
        }
    }

    // Sort Patients
    public void sortPatients() {
        patientList.bubbleSortBySeverity();
    }

    // System Report
    public void printSystemState() {
        System.out.println("\nHospital System Report");
        patientList.printList();
        treatmentQueue.printQueue();
        dischargeStack.printStack();
    }
    // Methods time complexities indicated in their classes
}