package ecommerce.core;

import java.util.Locale;

public class OrderProcessor {
    private static final double DISCOUNT_THRESHOLD = 100.00;
    private static final double DISCOUNT_RATE = 0.90;

    private final EmailSender emailSender;

    // Dependency Injection: the EmailSender is supplied from outside
    public OrderProcessor(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    public double placeOrder(String customerEmail, double amount) {
        // Rule 1: Input Validation
        if (amount <= 0) {
            throw new IllegalArgumentException("Order amount must be greater than zero.");
        }

        // Rule 2: Discount Rule (10% off at $100.00 or more)
        double finalAmount = amount;
        if (amount >= DISCOUNT_THRESHOLD) {
            finalAmount = amount * DISCOUNT_RATE;
        }

        // Rule 3: Email Notification
        String message = String.format(Locale.US,
                "Order confirmed. Total charged: $%.2f", finalAmount);
        emailSender.sendEmail(customerEmail, message);

        return finalAmount;
    }
}
