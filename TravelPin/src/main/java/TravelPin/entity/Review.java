package TravelPin.entity;

public class Review {
    private int userId;
    private int destinationId;
    private int rating;
    private String comment;

    public Review(int userId, int destinationId, int rating, String comment) {
        this.userId = userId;
        this.destinationId = destinationId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getUserId() { return userId; }
    public int getDestinationId() { return destinationId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}