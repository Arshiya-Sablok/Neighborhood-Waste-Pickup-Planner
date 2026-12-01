package NeighborhoodWastePickupPlanner;

public class Vehicle {

    private int vehicleId;
    private String vehicleNumber;

    public Vehicle(int vehicleId, String vehicleNumber) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void display() {
        System.out.println("Vehicle: " + vehicleNumber);
    }
}