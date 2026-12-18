
package busdirectory;

public class SingleLinkedList {

    class Node {
        BusStop data;
        Node next;

        Node(BusStop data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;

    // 1. INSERTION
    public void insert(BusStop stop) {

        Node newNode = new Node(stop);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // 2. LINEAR SEARCH BY NAME
    public BusStop searchByName(String name) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.name.equalsIgnoreCase(name)) {
                return temp.data;
            }

            temp = temp.next;
        }

        return null;
    }

    // 3. LINEAR SEARCH BY ID
    public BusStop searchById(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.id == id) {
                return temp.data;
            }

            temp = temp.next;
        }

        return null;
    }

    // 4. DUPLICATE ID CHECKING
    public boolean containsId(int id) {
        return searchById(id) != null;
    }

    // 5. DELETION
    public boolean delete(int id) {

        if (head == null) {
            return false;
        }

        if (head.data.id == id) {
            head = head.next;
            return true;
        }

        Node temp = head;

        while (temp.next != null) {

            if (temp.next.data.id == id) {
                temp.next = temp.next.next;
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // 6. TRAVERSAL
    public void display() {

        if (head == null) {
            System.out.println("Directory is empty!");
            return;
        }

        Node temp = head;

        System.out.println("\n--- BUS STOP DIRECTORY ---");

        while (temp != null) {

            temp.data.display();
            System.out.println("---------------------");

            temp = temp.next;
        }
    }

    // 7. BUBBLE SORT BY BUS STOP NAME
    public void bubbleSort() {

        if (head == null || head.next == null) {
            System.out.println("Not enough stops to sort.");
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            Node temp = head;

            while (temp.next != null) {

                if (temp.data.name.compareToIgnoreCase(
                        temp.next.data.name) > 0) {

                    BusStop t = temp.data;
                    temp.data = temp.next.data;
                    temp.next.data = t;

                    swapped = true;
                }

                temp = temp.next;
            }

        } while (swapped);

        System.out.println("Bus stops sorted alphabetically!");
    }

    // Get the route number currently stored
    public int getRouteNumber() {
        return head.data.routeNumber;
    }

}
