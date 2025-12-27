public class PatientList {
    private class Node {
        Patient patient;
        Node next;

        Node(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }
//Task 1 and Task 4's sorting is in that class
    private Node head;

    public PatientList() {
        this.head = null;
    }

    public void addPatient(Patient p) { // Time complexity: O(n) - Linear
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }


    public Patient removePatient(int id) { // Same as addPatient Time complexity: O(n) - Linear
        if (head == null) return null;

        if (head.patient.id == id) {
            Patient removed = head.patient;
            head = head.next;
            return removed;
        }

        Node current = head;
        while (current.next != null && current.next.patient.id != id) {
            current = current.next;
        }

        if (current.next == null) return null;

        Patient removed = current.next.patient;
        current.next = current.next.next;
        return removed;
    }

    public Patient findPatient(int id) {
        Node current = head;
        while (current != null) {
            if (current.patient.id == id) {
                return current.patient;
            }
            current = current.next;
        }
        return null;
    }


    public void bubbleSortBySeverity() {  // O(n square) is quadratic time
        // This part is bubble sorting part algorithm is below of the method
        if (head == null || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {


                if (current.patient.severity < current.next.patient.severity) {
                    Patient temp = current.patient;
                    current.patient = current.next.patient;
                    current.next.patient = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
        System.out.println(">> List Sorted by Severity (High to Low).");
    }

    // Print all patients
    public void printList() {
        if (head == null) {
            System.out.println("Patient List is empty.");
            return;
        }
        System.out.println("Admitted Patients List");
        Node current = head;
        while (current != null) {
            System.out.println(current.patient);
            current = current.next;
        }
    }
}