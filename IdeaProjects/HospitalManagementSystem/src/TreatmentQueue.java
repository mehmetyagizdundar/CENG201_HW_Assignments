public class TreatmentQueue {

    private class Node {
        TreatmentRequest request;
        Node next;

        Node(TreatmentRequest request) {
            this.request = request;
            this.next = null;
        }
    }


    private Node headPriority, tailPriority;  // Priority cases
    private Node headNormal, tailNormal;     // Normal cases

    public TreatmentQueue() {
        this.headPriority = null;
        this.tailPriority = null;
        this.headNormal = null;
        this.tailNormal = null;
    }

    // Enq
    public void enqueue(TreatmentRequest req) { // Time comp is O(1) Constant time because of tail pointer
        Node newNode = new Node(req);

        if (req.isPriority) {
            // Add to Priority Lane
            if (tailPriority == null) {
                headPriority = newNode;
                tailPriority = newNode;
            } else {
                tailPriority.next = newNode;
                tailPriority = newNode;
            }
            System.out.println("Enqueued (PRIORITY): " + req.patientId);
        } else {
            // Add to Normal Lane
            if (tailNormal == null) {
                headNormal = newNode;
                tailNormal = newNode;
            } else {
                tailNormal.next = newNode;
                tailNormal = newNode;
            }
            System.out.println("Enqueued (Normal): " + req.patientId);
        }
    }

    // Deq
    public TreatmentRequest dequeue() { // This one is same as enqueue O(1)
        // 1. Check Priority Lane first
        if (headPriority != null) {
            TreatmentRequest data = headPriority.request;
            headPriority = headPriority.next;
            if (headPriority == null) {
                tailPriority = null;
            }
            return data;
        }

        // Check Normal Lane if Priority is empty
        if (headNormal != null) {
            TreatmentRequest data = headNormal.request;
            headNormal = headNormal.next;
            if (headNormal == null) {
                tailNormal = null;
            } //Task 2 includes enqueue dequeue
            return data;
        }

        System.out.println("Queue is empty.");
        return null;
    }

    //Queue Status
    public void printQueue() {
        System.out.println("Treatment Queue Status");

        System.out.print("PRIORITY LANE: ");
        Node temp = headPriority;
        while (temp != null) {
            System.out.print(temp.request.patientId + " -> ");
            temp = temp.next;
        }
        System.out.println("END");

        System.out.print("NORMAL LANE:   ");
        temp = headNormal;
        while (temp != null) {
            System.out.print(temp.request.patientId + " -> ");
            temp = temp.next;
        }
        System.out.println("End");
    }
}