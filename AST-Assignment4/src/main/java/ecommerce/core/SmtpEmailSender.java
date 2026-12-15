package ecommerce.core;

// Real implementation: simulates slow network I/O (never used in unit tests)
public class SmtpEmailSender implements EmailSender {
    @Override
    public void sendEmail(String toAddress, String body) {
        try {
            Thread.sleep(2000); // simulated SMTP network latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Email sent to " + toAddress + ": " + body);
    }
}
