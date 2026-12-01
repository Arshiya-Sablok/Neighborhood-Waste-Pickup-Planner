package NeighborhoodWastePickupPlanner;

public class Truck extends Vehicle {

    private int capacity;
    private String assignedZone;

    public Truck(int vehicleId, String vehicleNumber, int capacity) {

        super(vehicleId, vehicleNumber);

        this.capacity = capacity;
        this.assignedZone = "Not Assigned";
    }

    public void assignZone(String zone) {

        assignedZone = zone;
    }

    public String getAssignedZone() {

        return assignedZone;
    }

    public void displayTruck() {

        System.out.println("Vehicle Number: " + getVehicleNumber());
        System.out.println("Capacity: " + capacity + " kg");
        System.out.println("Assigned Zone: " + assignedZone);
    }
}