package services;

import model.Review;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReviewService {
    private List<Review> reviews = new ArrayList<>();

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Review> getReviewsByProduct(int productId) {
        return reviews.stream()
                .filter(r -> r.getProductId() == productId)
                .collect(Collectors.toList());
    }

    public double getAverageRating(int productId) {
        List<Review> productReviews = getReviewsByProduct(productId);
        if (productReviews.isEmpty()) {
            return 0.0;
        }
        double sum = productReviews.stream().mapToInt(Review::getRating).sum();
        return sum / productReviews.size();
    }
}
