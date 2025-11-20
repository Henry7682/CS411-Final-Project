package com.example.terrierthrift.Payment;

public class PaymentProcessor {
    public static boolean completeTransaction(PaymentMethod paymentMethod, double amount){
        return true;
    }
    //have processor generate the receipt and the transaction
    public Receipt generateReceipt(){
        // call on paymentMethod to process payment
        //if success generate a receipt
        // if unsuccess generate a NoReceipt or something
        boolean success = PaymentProcessor.completeTransaction(paymentMethod, amount);
        if(success){
            // itemListing creator's id, user's id, amount
            return new Receipt();
        } else{
            return new Receipt();
        }
    }

}
