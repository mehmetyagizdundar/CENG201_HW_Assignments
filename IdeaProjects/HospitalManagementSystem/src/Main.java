public class Main {
    public static void main(String[] args) {
        System.out.println("Hospital management system test");

        HospitalSystem hospital = new HospitalSystem();
//Test file

        System.out.println("Registering Patients");
        hospital.addPatient(new Patient(101, "Ali", 3, 25));
        hospital.addPatient(new Patient(102, "Veli (EMERGENCY)", 9, 30));
        hospital.addPatient(new Patient(103, "Ayse", 2, 40));
        hospital.addPatient(new Patient(104, "Fatma (EMERGENCY)", 8, 70));
        hospital.addPatient(new Patient(105, "Mehmet", 1, 20));
        hospital.addPatient(new Patient(106, "Zeynep", 4, 35));
        hospital.addPatient(new Patient(107, "Can (CRITICAL)", 10, 80));
        hospital.addPatient(new Patient(108, "Elif", 5, 22));
        hospital.addPatient(new Patient(109, "Burak", 6, 28));
        hospital.addPatient(new Patient(110, "Selin", 7, 33));

        // Test Sort
        System.out.println("\n Sorting Patients by Severity "); //BS
        hospital.sortPatients();
        hospital.printSystemState();

        // Add Treatment Reqs
        System.out.println("\nTreatment Requests ");

        // Requests
        hospital.addTreatmentRequest(101, false);
        hospital.addTreatmentRequest(103, false);
        hospital.addTreatmentRequest(105, false);
        hospital.addTreatmentRequest(106, false);
        hospital.addTreatmentRequest(108, false);

        // Prio Reqs
        System.out.println("Priority patients");
        hospital.addTreatmentRequest(102, true); // Veli
        hospital.addTreatmentRequest(104, true); // Fatma
        hospital.addTreatmentRequest(107, true); // Can

        hospital.printSystemState();

        System.out.println("\nPatients");
        hospital.processNextPatient();
        hospital.processNextPatient();
        hospital.processNextPatient();
        hospital.processNextPatient();

        hospital.printSystemState();
    }
}