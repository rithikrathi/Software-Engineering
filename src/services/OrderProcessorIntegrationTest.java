package services;

import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorIntegrationTest {

    @Test
    public void testOrderProcessingAndShippingFlow() {

        ProductCatalogService catalogService = new ProductCatalogService();
        AdminService adminService = new AdminService(catalogService);
        OrderProcessor orderProcessor = new OrderProcessor();
        ShippingService shippingService = new ShippingService();


        Customer customer = new Customer(1, "Alice Johnson", "alice@email.com");


        Product product1 = new Product(101, "Blue Jeans", 49.99, 10, "Pants", "M", "Blue");
        Product product2 = new Product(102, "White T-Shirt", 19.99, 15, "Tops", "L", "White");


        adminService.addProduct(product1);
        adminService.addProduct(product2);

        // Create order
        Order order = new Order(1001, customer);
        order.addItem(new OrderItem(product1, 2));
        order.addItem(new OrderItem(product2, 1));

        int initialJeansStock = product1.getStockQuantity();
        int initialShirtStock = product2.getStockQuantity();


        String result = orderProcessor.processOrder(order);

        if (order.getStatus() == OrderStatus.PROCESSING) {

            assertEquals("Order processed successfully.", result);

            assertEquals(initialJeansStock - 2, product1.getStockQuantity());
            assertEquals(initialShirtStock - 1, product2.getStockQuantity());


            shippingService.shipOrder(order);
            assertEquals(OrderStatus.SHIPPED, order.getStatus());

            shippingService.markAsDelivered(order);
            assertEquals(OrderStatus.DELIVERED, order.getStatus());
        } else {

            assertEquals(OrderStatus.FAILED, order.getStatus());
            assertEquals(initialJeansStock, product1.getStockQuantity());
            assertEquals(initialShirtStock, product2.getStockQuantity());
        }
    }
}
