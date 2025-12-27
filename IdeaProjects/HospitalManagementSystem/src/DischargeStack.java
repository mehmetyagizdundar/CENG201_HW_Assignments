public class DischargeStack {
//Task 3 stack implementation of LIFO
    private class Node {
        DischargeRecord data;
        Node next;

        Node(DischargeRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public DischargeStack() {
        this.top = null;
    }

    // Push: Add to top
    public void push(DischargeRecord rec) { // Time complexity is O(1)
        Node newNode = new Node(rec);
        newNode.next = top;
        top = newNode;
        System.out.println("Pushed to Stack: " + rec.patient.name);
    }

    // Pop: Remove from top
    public DischargeRecord pop() { // time complexity is 0(1) constant time
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        DischargeRecord val = top.data;
        top = top.next;
        return val;
    }

    // Print Stack
    public void printStack() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Discharge History");
        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}