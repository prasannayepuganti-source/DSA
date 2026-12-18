
package busdirectory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating all seven data structure components
        ArrayOperations array = new ArrayOperations();

        SingleLinkedList directory = new SingleLinkedList();

        DoublyLinkedList route = new DoublyLinkedList();

        CircularLinkedList circular = new CircularLinkedList();

        QueueOperations queue = new QueueOperations();

        StackOperations stack = new StackOperations();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" BUS STOP AND ROUTE DIRECTORY");
            System.out.println("==================================");

            System.out.println("1. Add Bus Stop");
            System.out.println("2. Display Bus Stop Directory");
            System.out.println("3. Search Bus Stop (Linear Search)");
            System.out.println("4. Delete Bus Stop");
            System.out.println("5. Display Forward Route");
            System.out.println("6. Display Reverse Route");
            System.out.println("7. Sort Bus Stops (Bubble Sort)");
            System.out.println("8. Display Array");
            System.out.println("9. Display Circular Route");
            System.out.println("10. Add Passenger to Queue");
            System.out.println("11. Board Passenger (Dequeue)");
            System.out.println("12. Display Passenger Queue");
            System.out.println("13. Record Visited Bus Stop (Push)");
            System.out.println("14. Remove Recent Visit (Pop)");
            System.out.println("15. View Most Recent Stop (Peek)");
            System.out.println("16. Display Recent Visits");
            System.out.println("17. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ADD BUS STOP
                case 1:

                    System.out.print("Enter Stop ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (id <= 0) {
                        System.out.println("ID must be positive!");
                        break;
                    }

                    if (directory.containsId(id)) {
                        System.out.println("Duplicate ID!");
                        break;
                    }

                    System.out.print("Enter Stop Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Route Number: ");
                    int routeNo = sc.nextInt();

                    if (routeNo <= 0) {
                        System.out.println("Invalid route number!");
                        break;
                    }

                    if (directory.head != null &&
                        directory.getRouteNumber() != routeNo) {

                        System.out.println(
                            "This version supports one route at a time!");
                        break;
                    }

                    BusStop stop =
                        new BusStop(id, name, routeNo);

                    // Store in all four directory structures
                    if (array.add(stop)) {

                        directory.insert(stop);
                        route.insert(stop);
                        circular.insert(stop);

                        System.out.println(
                            "Bus Stop Added Successfully!");
                    }

                    break;

                // DISPLAY DIRECTORY
                case 2:

                    directory.display();
                    break;

                // LINEAR SEARCH
                case 3:

                    System.out.print("Enter Stop Name: ");
                    String searchName = sc.nextLine();

                    BusStop result =
                        directory.searchByName(searchName);

                    if (result != null) {
                        System.out.println("Bus Stop Found!");
                        result.display();
                    } else {
                        System.out.println("Bus Stop Not Found!");
                    }

                    break;

                // DELETE BUS STOP
                case 4:

                    System.out.print("Enter Stop ID: ");
                    int deleteId = sc.nextInt();

                    if (directory.delete(deleteId)) {

                        array.delete(deleteId);
                        route.delete(deleteId);
                        circular.delete(deleteId);

                        System.out.println(
                            "Bus Stop Deleted Successfully!");

                    } else {
                        System.out.println("Bus Stop Not Found!");
                    }

                    break;

                // FORWARD ROUTE
                case 5:

                    route.displayForward();
                    break;

                // REVERSE ROUTE
                case 6:

                    route.displayBackward();
                    break;

                // BUBBLE SORT
                case 7:

                    directory.bubbleSort();
                    directory.display();
                    break;

                // ARRAY
                case 8:

                    array.display();
                    break;

                // CIRCULAR LINKED LIST
                case 9:

                    circular.display();
                    break;

                // QUEUE ENQUEUE
                case 10:

                    System.out.print("Enter Passenger Name: ");
                    String passenger = sc.nextLine();

                    if (passenger.trim().isEmpty()) {
                        System.out.println("Name cannot be empty!");
                    } else {
                        queue.enqueue(passenger);
                    }

                    break;

                // QUEUE DEQUEUE
                case 11:

                    queue.dequeue();
                    break;

                // DISPLAY QUEUE
                case 12:

                    queue.display();
                    break;

                // STACK PUSH
                case 13:

                    System.out.print("Enter Visited Stop Name: ");
                    String visited = sc.nextLine();

                    BusStop visitedStop =
                        directory.searchByName(visited);

                    if (visitedStop != null) {
                        stack.push(visitedStop.name);
                    } else {
                        System.out.println(
                            "Bus Stop Not Found in Directory!");
                    }

                    break;

                // STACK POP
                case 14:

                    stack.pop();
                    break;

                // STACK PEEK
                case 15:

                    stack.peek();
                    break;

                // DISPLAY STACK
                case 16:

                    stack.display();
                    break;

                // EXIT
                case 17:

                    System.out.println(
                        "Thank you for using Bus Directory!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 17);

        sc.close();
    }
}
