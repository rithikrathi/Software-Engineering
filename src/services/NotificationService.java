package services;

import model.Order;

public class NotificationService {

    public void sendOrderConfirmation(Order order) {
        System.out.println("[Notification] Order #" + order.getId() +
                " confirmed for " + order.getCustomer().getName());
    }

    public void sendShipmentNotification(Order order) {
        System.out.println("[Notification] Order #" + order.getId() +
                " has been shipped. Current status: " + order.getStatus());
    }
}
