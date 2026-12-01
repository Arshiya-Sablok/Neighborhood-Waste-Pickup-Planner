package NeighborhoodWastePickupPlanner;

public class Household {

    private int houseId;
    private String ownerName;
    private String zone;

    public Household(int houseId, String ownerName, String zone) {

        this.houseId = houseId;
        this.ownerName = ownerName;
        this.zone = zone;
    }

    public int getHouseId() {
        return houseId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getZone() {
        return zone;
    }

    public void display() {

        System.out.println("House ID: " + houseId);
        System.out.println("Owner: " + ownerName);
        System.out.println("Zone: " + zone);
    }
}