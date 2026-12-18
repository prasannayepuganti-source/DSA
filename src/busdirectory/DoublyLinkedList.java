
package busdirectory;

public class DoublyLinkedList {

    class Node {
        BusStop data;
        Node prev;
        Node next;

        Node(BusStop data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;

    // 1. INSERTION
    public void insert(BusStop stop) {

        Node newNode = new Node(stop);

        if (head == null) {
            head = tail = newNode;
        } else {

            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // 2. DELETION
    public boolean delete(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.id == id) {

                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    head = temp.next;
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    tail = temp.prev;
                }

                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // 3. FORWARD TRAVERSAL
    public void displayForward() {

        if (head == null) {
            System.out.println("No route available!");
            return;
        }

        Node temp = head;

        System.out.println("\n--- FORWARD BUS ROUTE ---");

        while (temp != null) {

            System.out.print(temp.data.name);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }

    // 4. BACKWARD TRAVERSAL
    public void displayBackward() {

        if (tail == null) {
            System.out.println("No route available!");
            return;
        }

        Node temp = tail;

        System.out.println("\n--- REVERSE BUS ROUTE ---");

        while (temp != null) {

            System.out.print(temp.data.name);

            if (temp.prev != null) {
                System.out.print(" -> ");
            }

            temp = temp.prev;
        }

        System.out.println();
    }

}
