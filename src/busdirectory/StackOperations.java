
package busdirectory;

public class StackOperations {

    class Node {
        String stopName;
        Node next;

        Node(String stopName) {
            this.stopName = stopName;
            this.next = null;
        }
    }

    Node top = null;

    // Push bus stop
    public void push(String name) {

        Node newNode = new Node(name);

        newNode.next = top;
        top = newNode;

        System.out.println(name + " added to recent visits.");
    }

    // Pop bus stop
    public void pop() {

        if (top == null) {
            System.out.println("Stack is empty!");
            return;
        }

        System.out.println(
            "Removed recent stop: " + top.stopName
        );

        top = top.next;
    }

    // Peek
    public void peek() {

        if (top == null) {
            System.out.println("Stack is empty!");
        } else {
            System.out.println(
                "Most recent stop: " + top.stopName
            );
        }
    }

    // Display stack
    public void display() {

        if (top == null) {
            System.out.println("No recent visits!");
            return;
        }

        Node temp = top;

        System.out.println("\n--- RECENTLY VISITED STOPS ---");

        while (temp != null) {
            System.out.println(temp.stopName);
            temp = temp.next;
        }
    }
}
