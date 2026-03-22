package TravelPin.dao;

import java.sql.*;
import TravelPin.entity.Destination;
import TravelPin.util.DBConnection;

public class DestinationDAO {

    // ➕ ADD
    public void addDestination(Destination d) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO destination(name,location) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, d.getName());
            ps.setString(2, d.getLocation());

            ps.executeUpdate();
            System.out.println("✅ Destination Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 👀 VIEW ALL
    public void viewDestinations() {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM destination";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            System.out.println("\n--- Destination List ---");
            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Location: " + rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✏️ UPDATE
    public void updateDestination(int id, String name, String location) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "UPDATE destination SET name=?, location=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, name);
            ps.setString(2, location);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Updated Successfully");
            else
                System.out.println("❌ ID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ❌ DELETE
    public void deleteDestination(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "DELETE FROM destination WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Deleted Successfully");
            else
                System.out.println("❌ ID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}