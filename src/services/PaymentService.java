package services;

import model.Order;

import java.util.Random;

public class PaymentService {
    private final Random random = new Random();

    public boolean processPayment(Order order) {
        // Simulate a random payment outcome
        return random.nextBoolean();
    }
}
