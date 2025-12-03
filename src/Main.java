import model.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        ProductCatalogService catalogService = new ProductCatalogService();
        AdminService adminService = new AdminService(catalogService);
        ReviewService reviewService = new ReviewService();
        OrderProcessor orderProcessor = new OrderProcessor();
        ShippingService shippingService = new ShippingService();
        NotificationService notificationService = new NotificationService();

        Customer customer1 = new Customer(1, "Alice Johnson", "alice@email.com");
        Customer customer2 = new Customer(2, "Bob Smith", "bob@email.com");

        Product product1 = new Product(101, "Blue Jeans", 49.99, 10, "Pants", "M", "Blue");
        Product product2 = new Product(102, "White T-Shirt", 19.99, 15, "Tops", "L", "White");
        Product product3 = new Product(103, "Black Jacket", 89.99, 5, "Outerwear", "M", "Black");
        Product product4 = new Product(104, "Red Dress", 59.99, 8, "Dresses", "S", "Red");
        Product product5 = new Product(105, "Gray Sweater", 39.99, 12, "Tops", "L", "Gray");

        adminService.addProduct(product1);
        adminService.addProduct(product2);
        adminService.addProduct(product3);
        adminService.addProduct(product4);
        adminService.addProduct(product5);

        System.out.println("=== Admin: Adding Products ===");
        System.out.println("Products added to catalog: " + catalogService.getAllProducts().size());
        System.out.println();

        System.out.println("=== Product Filtering ===");
        System.out.println("Products in 'Tops' category:");
        for (Product p : catalogService.filterByCategory("Tops")) {
            System.out.println("  - " + p.getName() + " ($" + p.getPrice() + ")");
        }
        System.out.println();

        System.out.println("Products in price range $20-$50:");
        for (Product p : catalogService.filterByPriceRange(20.0, 50.0)) {
            System.out.println("  - " + p.getName() + " ($" + p.getPrice() + ")");
        }
        System.out.println();

        System.out.println("Products with size 'M':");
        for (Product p : catalogService.filterBySize("M")) {
            System.out.println("  - " + p.getName());
        }
        System.out.println();

        System.out.println("Products with color 'Blue':");
        for (Product p : catalogService.filterByColor("Blue")) {
            System.out.println("  - " + p.getName());
        }
        System.out.println();

        System.out.println("=== Customer Reviews ===");
        reviewService.addReview(new Review(1, 101, 5, "Great quality jeans!"));
        reviewService.addReview(new Review(2, 101, 4, "Good fit, comfortable"));
        reviewService.addReview(new Review(1, 102, 5, "Perfect white t-shirt"));
        reviewService.addReview(new Review(2, 103, 3, "Jacket is okay, a bit expensive"));

        System.out.println("Reviews for Product #101 (" + product1.getName() + "):");
        for (Review review : reviewService.getReviewsByProduct(101)) {
            System.out.println("  Rating: " + review.getRating() + "/5 - " + review.getComment());
        }
        System.out.println("Average Rating: " + String.format("%.1f", reviewService.getAverageRating(101)));
        System.out.println();

        System.out.println("=== Order Processing ===");
        Order order1 = new Order(1001, customer1);
        order1.addItem(new OrderItem(product1, 2));
        order1.addItem(new OrderItem(product2, 1));

        System.out.println("Order #" + order1.getId());
        System.out.println("Customer: " + order1.getCustomer().getName());
        System.out.println("Items:");
        for (OrderItem item : order1.getItems()) {
            System.out.println("  - " + item.getProduct().getName() + " x" + item.getQuantity()
                    + " @ $" + item.getProduct().getPrice());
        }
        System.out.println("Total: $" + String.format("%.2f", order1.getTotalPrice()));

        String result1 = orderProcessor.processOrder(order1);
        System.out.println("Result: " + result1);
        System.out.println("Status: " + order1.getStatus());
        System.out.println();

        notificationService.sendOrderConfirmation(order1);

        shippingService.shipOrder(order1);
        System.out.println("Order #" + order1.getId() + " status updated to: " + order1.getStatus());
        notificationService.sendShipmentNotification(order1);

        shippingService.markAsDelivered(order1);
        System.out.println("Order #" + order1.getId() + " status updated to: " + order1.getStatus());
        System.out.println();

        System.out.println("=== Final Order Summary ===");
        System.out.println("Order #" + order1.getId());
        System.out.println("Customer: " + order1.getCustomer().getName());
        System.out.println("Status: " + order1.getStatus());
        System.out.println("Total: $" + String.format("%.2f", order1.getTotalPrice()));
        System.out.println();

        System.out.println("=== Inventory Update ===");
        for (Product p : catalogService.getAllProducts()) {
            System.out.println(p.getName() + " - Stock: " + p.getStockQuantity());
        }
    }
}
