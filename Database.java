package NeighborhoodWastePickupPlanner;

import java.sql.*;
import java.util.ArrayList;

public class Database {

    static Connection con;

    // Connect to database
    public static void connect() {

        try {

            con = DriverManager.getConnection("jdbc:sqlite:waste.db");

            System.out.println("Database Connected!");

            Statement st = con.createStatement();

            // Household table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS households (" +
                "houseId INTEGER PRIMARY KEY, " +
                "ownerName TEXT, " +
                "zone TEXT)"
            );

            // Pickup request table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS requests (" +
                "id INTEGER PRIMARY KEY, " +
                "houseId INTEGER, " +
                "zone TEXT, " +
                "wasteType TEXT, " +
                "status TEXT)"
            );

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Save household
    public static void saveHousehold(Household h) {

        try {

            String sql = "INSERT OR REPLACE INTO households VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, h.getHouseId());
            ps.setString(2, h.getOwnerName());
            ps.setString(3, h.getZone());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Save pickup request
    public static void saveRequest(PickupRequest r) {

        try {

            String sql = "INSERT OR REPLACE INTO requests VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, r.getRequestId());
            ps.setInt(2, r.getHouseId());
            ps.setString(3, r.getZone());
            ps.setString(4, r.getWasteType());
            ps.setString(5, r.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Update pickup status
    public static void updateRequest(int id) {

        try {

            String sql = "UPDATE requests SET status=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Completed");
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Load households
    public static ArrayList<Household> loadHouseholds() {

        ArrayList<Household> list = new ArrayList<>();

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM households");

            while (rs.next()) {

                Household h = new Household(
                    rs.getInt("houseId"),
                    rs.getString("ownerName"),
                    rs.getString("zone")
                );

                list.add(h);
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        return list;
    }

    // Load pickup requests
    public static ArrayList<PickupRequest> loadRequests() {

        ArrayList<PickupRequest> list = new ArrayList<>();

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM requests");

            while (rs.next()) {

                PickupRequest r = new PickupRequest(
                    rs.getInt("id"),
                    rs.getInt("houseId"),
                    rs.getString("zone"),
                    rs.getString("wasteType"),
                    rs.getString("status")
                );

                list.add(r);
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        return list;
    }
}