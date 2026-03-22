package TravelPin.service;

import TravelPin.dao.ReviewDAO;
import TravelPin.entity.Review;

public class ReviewService {

    ReviewDAO dao = new ReviewDAO();

    public void addReview(int uid, int did, int rating, String comment) {
        Review r = new Review(uid, did, rating, comment);
        dao.addReview(r);
    }
}