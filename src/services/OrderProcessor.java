package services;

import model.Order;
import model.OrderStatus;

public class OrderProcessor {

    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public OrderProcessor() {
        this.paymentService = new PaymentService();
        this.inventoryService = new InventoryService();
    }

    public String processOrder(Order order) {
        boolean paymentOk = paymentService.processPayment(order);

        if (!paymentOk) {
            order.setStatus(OrderStatus.FAILED);
            return "Payment failed. Order not processed.";
        }

        inventoryService.updateStock(order);
        order.setStatus(OrderStatus.PROCESSING);
        return "Order processed successfully.";
    }
}
