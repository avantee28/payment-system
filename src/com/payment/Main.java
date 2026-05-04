package com.payment;

public class Main {
    public static void main(String[] args) {

        // Create accounts
        Account user1 = new Account("Avantee", 5000);
        Account user2 = new Account("Rahul", 2000);

        // Create payment
        Payment payment = new Payment(user1, user2, 1500);

        // Process payment
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayment(payment);

        // Print results
        System.out.println("Sender Balance: " + user1.getBalance());
        System.out.println("Receiver Balance: " + user2.getBalance());
        System.out.println("Transaction Status: " + payment.getStatus());
    }
}