package NeighborhoodWastePickupPlanner;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // HashMaps
    static HashMap<Integer, Household> households = new HashMap<>();

    static HashMap<Integer, Vehicle> vehicles = new HashMap<>();

    static HashMap<String, Queue<PickupRequest>> zones = new HashMap<>();

    // Store all requests
    static ArrayList<PickupRequest> requests = new ArrayList<>();

    static int requestId = 1;

    public static void main(String[] args) {

        Database.connect();

        // Load previous data
        loadData();

        // Add sample vehicle
        Truck t = new Truck(1, "PB-01-1234", 1000);

        vehicles.put(1, t);

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println(" NEIGHBORHOOD WASTE PICKUP PLANNER");
            System.out.println("====================================");

            System.out.println("1. Register Household");
            System.out.println("2. View Households");
            System.out.println("3. Add Pickup Request");
            System.out.println("4. View All Pickup Requests");
            System.out.println("5. View Pending Requests");
            System.out.println("6. Complete Pickup");
            System.out.println("7. Assign Vehicle");
            System.out.println("8. View Vehicles");
            System.out.println("9. Generate Zone Report");
            System.out.println("10. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerHousehold();
                    break;

                case 2:
                    viewHouseholds();
                    break;

                case 3:
                    addRequest();
                    break;

                case 4:
                    viewRequests();
                    break;

                case 5:
                    viewPendingRequests();
                    break;

                case 6:
                    completePickup();
                    break;

                case 7:
                    assignVehicle();
                    break;

                case 8:
                    viewVehicles();
                    break;

                case 9:
                    zoneReport();
                    break;

                case 10:
                    System.out.println("Thank you for using our application!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 10);
    }

    // Load saved data from database
    public static void loadData() {

        ArrayList<Household> savedHouseholds =
                Database.loadHouseholds();

        for (Household h : savedHouseholds) {

            households.put(h.getHouseId(), h);
        }

        requests = Database.loadRequests();

        for (PickupRequest r : requests) {

            if (r.getRequestId() >= requestId) {

                requestId = r.getRequestId() + 1;
            }

            if (r.getStatus().equals("Pending")) {

                if (!zones.containsKey(r.getZone())) {

                    zones.put(r.getZone(), new LinkedList<>());
                }

                zones.get(r.getZone()).add(r);
            }
        }

        System.out.println("Previous Data Loaded Successfully!");
    }

    // Register Household
    public static void registerHousehold() {

        System.out.print("Enter House ID: ");

        int id = sc.nextInt();

        if (households.containsKey(id)) {

            System.out.println("Household Already Exists!");

            return;
        }

        sc.nextLine();

        System.out.print("Enter Owner Name: ");

        String name = sc.nextLine();

        System.out.print("Enter Zone: ");

        String zone = sc.nextLine();

        Household h = new Household(id, name, zone);

        households.put(id, h);

        Database.saveHousehold(h);

        System.out.println("Household Registered Successfully!");
    }

    // View Households
    public static void viewHouseholds() {

        if (households.isEmpty()) {

            System.out.println("No Households Registered!");

            return;
        }

        for (Household h : households.values()) {

            h.display();

            System.out.println("-------------------");
        }
    }

    // Add Pickup Request
    public static void addRequest() {

        System.out.print("Enter House ID: ");

        int houseId = sc.nextInt();

        Household h = households.get(houseId);

        if (h == null) {

            System.out.println("Household Not Found!");

            return;
        }

        sc.nextLine();

        System.out.print("Enter Waste Type: ");

        String waste = sc.nextLine();

        String zone = h.getZone();

        PickupRequest r = new PickupRequest(
                requestId,
                houseId,
                zone,
                waste,
                "Pending"
        );

        requests.add(r);

        // Add request to zone queue
        if (!zones.containsKey(zone)) {

            zones.put(zone, new LinkedList<>());
        }

        zones.get(zone).add(r);

        Database.saveRequest(r);

        System.out.println("Pickup Request Added Successfully!");

        requestId++;
    }

    // View All Requests
    public static void viewRequests() {

        if (requests.isEmpty()) {

            System.out.println("No Requests Available!");

            return;
        }

        for (PickupRequest r : requests) {

            r.display();
        }
    }

    // View Pending Requests
    public static void viewPendingRequests() {

        boolean found = false;

        for (PickupRequest r : requests) {

            if (r.getStatus().equals("Pending")) {

                r.display();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No Pending Requests!");
        }
    }

    // Complete Pickup
    public static void completePickup() {

        System.out.print("Enter Zone: ");

        sc.nextLine();

        String zone = sc.nextLine();

        if (!zones.containsKey(zone) || zones.get(zone).isEmpty()) {

            System.out.println("No Pickup Requests in this Zone!");

            return;
        }

        // FIFO Queue
        PickupRequest r = zones.get(zone).poll();

        r.setStatus("Completed");

        Database.updateRequest(r.getRequestId());

        System.out.println("Pickup Completed Successfully!");

        System.out.println("Completed Request ID: " + r.getRequestId());
    }

    // Assign Vehicle
    public static void assignVehicle() {

        System.out.print("Enter Vehicle ID: ");

        int id = sc.nextInt();

        Vehicle v = vehicles.get(id);

        if (v == null) {

            System.out.println("Vehicle Not Found!");

            return;
        }

        sc.nextLine();

        System.out.print("Enter Zone: ");

        String zone = sc.nextLine();

        if (v instanceof Truck) {

            Truck t = (Truck) v;

            t.assignZone(zone);

            System.out.println("Vehicle Assigned Successfully!");
        }
    }

    // View Vehicles
    public static void viewVehicles() {

        System.out.println("\n===== VEHICLE DETAILS =====");

        for (Vehicle v : vehicles.values()) {

            if (v instanceof Truck) {

                Truck t = (Truck) v;

                t.displayTruck();
            }
        }
    }

    // Zone Report using Stream API and Comparator
    public static void zoneReport() {

        System.out.println("\n===== ZONE REPORT =====");

        Map<String, Long> report = requests.stream()

                .filter(r -> r.getStatus().equals("Pending"))

                .collect(Collectors.groupingBy(
                        PickupRequest::getZone,
                        Collectors.counting()
                ));

        // Comparator
        Comparator<Map.Entry<String, Long>> comparator =
                Comparator.comparingLong(Map.Entry::getValue);

        report.entrySet()

                .stream()

                .sorted(comparator.reversed())

                .forEach(e -> {

                    System.out.println(
                            "Zone: " + e.getKey()
                                    + " | Pending Requests: " + e.getValue()
                    );
                });
    }
}