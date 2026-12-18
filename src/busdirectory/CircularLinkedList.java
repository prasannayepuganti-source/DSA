
package busdirectory;

public class CircularLinkedList {

    class Node {
        BusStop data;
        Node next;

        Node(BusStop data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;

    // Insert bus stop
    public void insert(BusStop stop) {

        Node newNode = new Node(stop);

        if (head == null) {

            head = tail = newNode;
            tail.next = head;

        } else {

            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Delete bus stop
    public void delete(int id) {

        if (head == null) {
            return;
        }

        Node current = head;
        Node previous = tail;

        do {

            if (current.data.id == id) {

                if (current == head && current == tail) {
                    head = tail = null;
                }

                else if (current == head) {
                    head = head.next;
                    tail.next = head;
                }

                else if (current == tail) {
                    tail = previous;
                    tail.next = head;
                }

                else {
                    previous.next = current.next;
                }

                return;
            }

            previous = current;
            current = current.next;

        } while (current != head);
    }

    // Display circular route
    public void display() {

        if (head == null) {
            System.out.println("Circular route is empty!");
            return;
        }

        Node temp = head;

        System.out.println("\n--- CIRCULAR BUS ROUTE ---");

        do {

            System.out.print(temp.data.name + " -> ");
            temp = temp.next;

        } while (temp != head);

        System.out.println("(Back to " + head.data.name + ")");
    }
}
