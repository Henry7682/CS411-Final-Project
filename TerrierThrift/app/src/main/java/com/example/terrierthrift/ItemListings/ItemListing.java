package com.example.terrierthrift.ItemListings;

import com.example.terrierthrift.User;

import java.net.URL;
import java.util.List;
//class for item listing
public class ItemListing {

    private int listingID;
    private String title;
    private String description;
    private List<String> categories;
    private List<Photo> photos;
    private boolean isTradeOption;
    private boolean activeStatus;
    private String condition;
    private int ownerUserID;
    private double price;

    //Constructor
    public ItemListing(int listingID, String title, String description, List<String> categories,
                       boolean isTradeOption, String condition, int ownerUserID, double price) {
        this.listingID = listingID;
        this.title = title;
        this.description = description;
        this.categories = categories;
        this.isTradeOption = isTradeOption;
        this.condition = condition;
        this.ownerUserID = ownerUserID;
        this.price = price;
        this.activeStatus = true;
    }

//methods

    public boolean validate() {
        return title != null && !title.isEmpty()
                && description != null && !description.isEmpty()
                && photos != null && !photos.isEmpty() && price != null;
    }

    public void associatePhotos(List<Photo> photos) {
        this.photos = photos;
    }

    public void associateUser(User user) {
        this.ownerUserID = user.getID();
    }

    public void submit() {
        if (validate()) {
            System.out.println("Listing submitted: " + title);
            //marketplace feed
        } else {
            System.out.println("Listing invalid, please check required fields.");
        }
    }

    public boolean isAvailable() {
        return activeStatus;
    }

    public URL thumbnailUrl() {
        if (photos != null && !photos.isEmpty()) {
            Photo primary = photos.get(0);
            try {
                return new URL(primary.getFilePath().toString());
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    public boolean matches(ListingSpecification spec) {
        //listing specification
        return false;
    }

    //getter and setter methods
    public int getListingID() { return listingID; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean getTradeOption() { return isTradeOption; }
    public String getCondition() { return condition; }
    public int getOwnerUserID() { return ownerUserID; }
    public List<Photo> getPhotos() { return photos; }
    public int getPrice { return price; }
    public void deactivate() { this.activeStatus = false; }
}
