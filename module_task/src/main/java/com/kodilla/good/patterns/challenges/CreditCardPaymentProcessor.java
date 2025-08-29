package com.kodilla.good.patterns.challenges;

public class CreditCardPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount, double totalAmount) {
        if (isCorrectSum(amount, totalAmount)) {
            System.out.println("Paid by credit card");
            return true;
        } else {
            System.out.println("Your total sum is: " + totalAmount +  ", you have: " + amount);
            return false;
        }
    }

    private boolean isCorrectSum(double amount, double totalAmount) {
        if (amount >= totalAmount) {
            return true;
        } else {
            return false;
        }
    }
}
