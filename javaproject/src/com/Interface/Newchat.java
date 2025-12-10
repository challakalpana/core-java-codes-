package com.Interface;

public class Newchat {

}
interface Payment {
    void validate();
    void processPayment(double amount);
}

// Implement specific payment logic for Credit Card
class CreditCardPayment implements Payment {
    private String cardNumber;
    private String expiryDate;
    private String cvv;

    public CreditCardPayment(String cardNumber, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    public void validate() {
        System.out.println("Validating credit card details...");
        // Add validation logic here
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
        // Add payment processing logic here
    }
}

// Implement specific payment logic for UPI
class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void validate() {
        System.out.println("Validating UPI ID...");
        // Add validation logic here
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI payment of $" + amount);
        // Add payment processing logic here
    }
}

// Implement specific payment logic for PayPal
class PayPalPayment implements Payment {
    private String paypalId;

    public PayPalPayment(String paypalId) {
        this.paypalId = paypalId;
    }

    @Override
    public void validate() {
        System.out.println("Validating PayPal ID...");
        // Add validation logic here
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
        // Add payment processing logic here
    }
}
/*
public class Main {
    public static void main(String[] args) {
        Payment creditCardPayment = new CreditCardPayment("1234567890123456", "12/2025", "123");
        creditCardPayment.validate();
        creditCardPayment.processPayment(100.0);

        Payment upiPayment = new UpiPayment("user@upi");
        upiPayment.validate();
        upiPayment.processPayment(50.0);

        Payment paypalPayment = new PayPalPayment("user@paypal.com");
        paypalPayment.validate();
        paypalPayment.processPayment(200.0);
    }
}*/

