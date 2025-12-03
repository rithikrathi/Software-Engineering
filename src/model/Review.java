package model;

public class Review {
    private int customerId;
    private int productId;
    private int rating; // 1–5
    private String comment;

    public Review(int customerId, int productId, int rating, String comment) {
        this.customerId = customerId;
        this.productId = productId;
        this.rating = rating;
        this.comment = comment;
    }

    public int getCustomerId() { return customerId; }
    public int getProductId() { return productId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}
