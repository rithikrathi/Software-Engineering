package services;

import model.Order;
import model.OrderItem;
import model.Product;

public class InventoryService {

    public void updateStock(Order order) {
        for (OrderItem item : order.getItems()) {
            Product p = item.getProduct();
            p.reduceStock(item.getQuantity());
        }
    }
}
