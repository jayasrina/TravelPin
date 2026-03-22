package TravelPin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import TravelPin.entity.Review;
import TravelPin.util.DBConnection;

public class ReviewDAO {

    public void addReview(Review r) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO review(user_id,destination_id,rating,comment) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getDestinationId());
            ps.setInt(3, r.getRating());
            ps.setString(4, r.getComment());

            ps.executeUpdate();
            System.out.println("Review added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}