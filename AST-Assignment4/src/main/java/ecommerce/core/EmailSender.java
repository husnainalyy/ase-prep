package ecommerce.core;

// Abstraction over external email I/O so tests can inject a mock
public interface EmailSender {
    void sendEmail(String toAddress, String body);
}
