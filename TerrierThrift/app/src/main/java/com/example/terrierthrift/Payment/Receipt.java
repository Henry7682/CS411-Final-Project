package com.example.terrierthrift.Payment;

import com.example.terrierthrift.ItemListings.ItemListing;

public class Receipt {
    private int buyerID;
    private int sellerID;
    private ItemListing itemListing;
    private double amount;
    public Receipt(){

    }
    public Receipt(int buyerID, int sellerID, double amount, PaymentMethod paymentMethod, int itemListingID){

    }
}
