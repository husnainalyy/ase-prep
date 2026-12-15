package ecommerce.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ecommerce.core.EmailSender;
import ecommerce.core.OrderProcessor;

// Pre-built Manual Mock (records email calls in memory with zero network I/O)
class MockEmailSender implements EmailSender {
    private String lastRecipient;
    private String lastBody;
    private int callCount;

    @Override
    public void sendEmail(String toAddress, String body) {
        this.lastRecipient = toAddress;
        this.lastBody = body;
        this.callCount++;
    }

    public String getLastRecipient() {
        return lastRecipient;
    }

    public String getLastBody() {
        return lastBody;
    }

    public int getCallCount() {
        return callCount;
    }
}

public class OrderProcessorTest {
    private MockEmailSender mockEmailSender;
    private OrderProcessor orderProcessor;

    @BeforeEach
    void setUp() {
        // Shared Arrange: fresh mock and OrderProcessor before every test
        mockEmailSender = new MockEmailSender();
        orderProcessor = new OrderProcessor(mockEmailSender);
    }

    // Test 1 — Standard Order ($50.00, No Discount)
    @Test
    void standardOrderBelowThresholdChargesFullAmountAndSendsConfirmation() {
        // Arrange
        String customerEmail = "alice@test.com";
        double amount = 50.0;

        // Act
        double totalCharged = orderProcessor.placeOrder(customerEmail, amount);

        // Assert
        assertEquals(50.00, totalCharged, 0.001);
        assertEquals(1, mockEmailSender.getCallCount());
        assertEquals("alice@test.com", mockEmailSender.getLastRecipient());
        assertEquals("Order confirmed. Total charged: $50.00", mockEmailSender.getLastBody());
    }

    // Test 2 — Discounted Order ($200.00, 10% Discount)
    @Test
    void orderAboveThresholdAppliesTenPercentDiscountAndSendsConfirmation() {
        // Arrange
        String customerEmail = "bob@test.com";
        double amount = 200.0;

        // Act
        double totalCharged = orderProcessor.placeOrder(customerEmail, amount);

        // Assert
        assertEquals(180.00, totalCharged, 0.001);
        assertEquals(1, mockEmailSender.getCallCount());
        assertEquals("bob@test.com", mockEmailSender.getLastRecipient());
        assertEquals("Order confirmed. Total charged: $180.00", mockEmailSender.getLastBody());
    }

    // Test 3 — Boundary Order ($100.00 Threshold)
    @Test
    void orderAtExactThresholdAppliesTenPercentDiscount() {
        // Arrange
        String customerEmail = "claire@test.com";
        double amount = 100.0;

        // Act
        double totalCharged = orderProcessor.placeOrder(customerEmail, amount);

        // Assert
        assertEquals(90.00, totalCharged, 0.001);
        assertEquals(1, mockEmailSender.getCallCount());
        assertEquals("claire@test.com", mockEmailSender.getLastRecipient());
        assertEquals("Order confirmed. Total charged: $90.00", mockEmailSender.getLastBody());
    }

    // Test 4 — Invalid Order ($0.00 or Negative Amount)
    @Test
    void zeroOrNegativeAmountThrowsExceptionAndSendsNoEmail() {
        // Arrange
        String customerEmail = "dave@test.com";
        double zeroAmount = 0.0;
        double negativeAmount = -15.0;

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> orderProcessor.placeOrder(customerEmail, zeroAmount));
        assertThrows(IllegalArgumentException.class,
                () -> orderProcessor.placeOrder(customerEmail, negativeAmount));

        // Assert: no confirmation email sent when validation fails
        assertEquals(0, mockEmailSender.getCallCount());
    }
}
