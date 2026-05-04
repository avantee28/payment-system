package com.payment;

public class PaymentProcessor {

    public void processPayment(Payment payment) {

        try {
            // Validation 1: amount must be positive
            if (payment.getAmount() <= 0) {
                throw new IllegalArgumentException("Amount must be greater than 0");
            }

            // Validation 2: sender and receiver should not be same
            if (payment.getSender() == payment.getReceiver()) {
                throw new IllegalArgumentException("Sender and Receiver cannot be same");
            }

            // Withdraw from sender (may throw exception)
            payment.getSender().withdraw(payment.getAmount());

            // Deposit to receiver
            payment.getReceiver().deposit(payment.getAmount());

            // Success
            payment.setStatus("SUCCESS");
            System.out.println(" Payment Successful!");

        } catch (Exception e) {
            // Handle all errors
            payment.setStatus("FAILED");
            System.out.println(" Payment Failed: " + e.getMessage());
        }
    }
}