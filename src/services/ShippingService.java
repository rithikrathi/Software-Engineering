package services;

import model.Order;
import model.OrderStatus;

public class ShippingService {

    public void shipOrder(Order order) {
        if (order.getStatus() == OrderStatus.PROCESSING) {
            order.setStatus(OrderStatus.SHIPPED);
        }
    }

    public void markAsDelivered(Order order) {
        if (order.getStatus() == OrderStatus.SHIPPED) {
            order.setStatus(OrderStatus.DELIVERED);
        }
    }
}
