package com.example.terrierthrift;

import com.example.terrierthrift.ItemListings.ItemListing;
import com.example.terrierthrift.Moderation.Moderator;
import com.example.terrierthrift.Moderation.ReportRepository;
import com.example.terrierthrift.Payment.PaymentProcessor;

import java.util.List;

public class SystemTerrierThrift {
    private List<Moderator> moderators;
    public PaymentProcessor paymentProcessor;

    public ReportRepository reportRepository;
    public List<Moderator> getModerators(){
        return moderators;
    }
    public void saveListing(ItemListing itemListing){

    }
    public void displayConfirmation(String message){
        //TODO: Display confirmation message to user; make ui component

        System.out.println(message);
    }

}
