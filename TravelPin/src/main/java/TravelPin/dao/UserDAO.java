package TravelPin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import TravelPin.entity.User;
import TravelPin.util.DBConnection;

public class UserDAO {

    public void addUser(User user) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO user(name,email) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());

            ps.executeUpdate();
            System.out.println("User added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}