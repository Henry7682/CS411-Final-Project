package com.example.terrierthrift.Payment;

public class PaymentTransaction {
    private PaymentMethod paymentMethod;
    private double amount;
    private ItemListing itemListing;
    public PaymentTransaction(PaymentMethod paymentMethod, double amount, ItemListing itemListing) {
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.itemListing = itemListing;
    }
}
