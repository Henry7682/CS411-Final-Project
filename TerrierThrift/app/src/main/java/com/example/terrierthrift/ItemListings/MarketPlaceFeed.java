package com.example.terrierthrift.ItemListings;

import com.example.terrierthrift.ItemListing;

import java.util.ArrayList;
import java.util.List;

public class MarketPlaceFeed {

    private int feedInt;
    private List<ItemListing> listings;

    //Constructor
    public MarketPlaceFeed(int feedInt) {
        this.feedInt = feedInt;
        this.listings = new ArrayList<>();
    }

    //methods

    public void addListing(ItemListing listing) {
        if (listing != null && listing.isAvailable()) {
            listings.add(listing);
            System.out.println("Listing added: " + listing.getTitle());
        } else {
            System.out.println("Cannot add null or inactive listing.");
        }
    }

    public void removeListing(ItemListing listing) {
        if (listings.remove(listing)) {
            System.out.println("Listing removed: " + listing.getTitle());
        } else {
            System.out.println("Listing not found in feed.");
        }
    }

    public void editListing(ItemListing oldListing, ItemListing newListing) {
        int index = listings.indexOf(oldListing);
        if (index != -1) {
            listings.set(index, newListing);
            System.out.println("Listing updated: " + newListing.getTitle());
        } else {
            System.out.println("Original listing not found in feed.");
        }
    }

    public List<ItemListing> getListings() {
        return listings;
    }

    public int getFeedInt() {
        return feedInt;
    }

    public void setFeedInt(int feedInt) {
        this.feedInt = feedInt;
    }
}
