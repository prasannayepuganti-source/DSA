
package busdirectory;

public class QueueOperations {

    class Node {
        String passenger;
        Node next;

        Node(String passenger) {
            this.passenger = passenger;
            this.next = null;
        }
    }

    Node front = null;
    Node rear = null;

    // Enqueue passenger
    public void enqueue(String name) {

        Node newNode = new Node(name);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(name + " added to waiting queue.");
    }

    // Dequeue passenger
    public void dequeue() {

        if (front == null) {
            System.out.println("No passengers waiting!");
            return;
        }

        System.out.println(
            front.passenger + " boarded the bus."
        );

        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Display queue
    public void display() {

        if (front == null) {
            System.out.println("Queue is empty!");
            return;
        }

        Node temp = front;

        System.out.println("\n--- PASSENGER QUEUE ---");

        while (temp != null) {
            System.out.println(temp.passenger);
            temp = temp.next;
        }
    }
}
