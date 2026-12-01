package NeighborhoodWastePickupPlanner;

public class PickupRequest {

    private int requestId;
    private int houseId;
    private String zone;
    private String wasteType;
    private String status;

    public PickupRequest(int requestId, int houseId,
                         String zone, String wasteType, String status) {

        this.requestId = requestId;
        this.houseId = houseId;
        this.zone = zone;
        this.wasteType = wasteType;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public int getHouseId() {
        return houseId;
    }

    public String getZone() {
        return zone;
    }

    public String getWasteType() {
        return wasteType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void display() {

        System.out.println("Request ID: " + requestId);
        System.out.println("House ID: " + houseId);
        System.out.println("Zone: " + zone);
        System.out.println("Waste Type: " + wasteType);
        System.out.println("Status: " + status);

        System.out.println("-----------------------");
    }
}