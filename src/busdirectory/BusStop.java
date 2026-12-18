
package busdirectory;

public class BusStop {

    int id;
    String name;
    int routeNumber;

    public BusStop(int id, String name, int routeNumber) {
        this.id = id;
        this.name = name;
        this.routeNumber = routeNumber;
    }

    public void display() {
        System.out.println("Stop ID: " + id);
        System.out.println("Stop Name: " + name);
        System.out.println("Route Number: " + routeNumber);
    }
}
