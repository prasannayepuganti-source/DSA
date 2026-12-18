
package busdirectory;

public class ArrayOperations {

    BusStop[] stops = new BusStop[100];
    int count = 0;

    // Add bus stop to array
    public boolean add(BusStop stop) {

        if (count == stops.length) {
            System.out.println("Array is full!");
            return false;
        }

        stops[count] = stop;
        count++;
        return true;
    }

    // Delete bus stop from array
    public void delete(int id) {

        for (int i = 0; i < count; i++) {

            if (stops[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    stops[j] = stops[j + 1];
                }

                stops[count - 1] = null;
                count--;
                return;
            }
        }
    }

    // Display array elements
    public void display() {

        if (count == 0) {
            System.out.println("Array is empty!");
            return;
        }

        System.out.println("\n--- BUS STOPS STORED IN ARRAY ---");

        for (int i = 0; i < count; i++) {
            System.out.println(
                stops[i].id + " - " +
                stops[i].name + " - Route " +
                stops[i].routeNumber
            );
        }
    }
}
