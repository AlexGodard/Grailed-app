package me.godard.grailed_app.models;

import java.util.ArrayList;

/**
 * Created by alexgodard on 7/20/15.
 */
public class User {
    private int id;
    private String username;
    private int boughtAndSoldCount;
    private String location;
    private String measurements;
    private int wouldBuyAgainCount;
    private ArrayList<Listing> listings;
    private double itemAsDescribedScore;
    private double fastShipperScore;
    private double communicationScore;
    private String heightAndWeigth;
    private double score;

    public User(int id, String username){
        this.id = id;
        this.username = username;
    }

    public User() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getBoughtAndSoldCount() {
        return boughtAndSoldCount;
    }

    public void setBoughtAndSoldCount(int boughtAndSoldCount) {
        this.boughtAndSoldCount = boughtAndSoldCount;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMeasurements() {
        return measurements;
    }

    public void setMeasurements(String measurements) {
        this.measurements = measurements;
    }

    public int getWouldBuyAgainCount() {
        return wouldBuyAgainCount;
    }

    public void setWouldBuyAgainCount(int wouldBuyAgainCount) {
        this.wouldBuyAgainCount = wouldBuyAgainCount;
    }

    public ArrayList<Listing> getListings() {
        return listings;
    }

    public void setListings(ArrayList<Listing> listings) {
        this.listings = listings;
    }

    public double getItemAsDescribedScore() {
        return itemAsDescribedScore;
    }

    public void setItemAsDescribedScore(double itemAsDescribedScore) {
        this.itemAsDescribedScore = itemAsDescribedScore;
    }

    public double getFastShipperScore() {
        return fastShipperScore;
    }

    public void setFastShipperScore(double fastShipperScore) {
        this.fastShipperScore = fastShipperScore;
    }

    public double getCommunicationScore() {
        return communicationScore;
    }

    public void setCommunicationScore(double communicationScore) {
        this.communicationScore = communicationScore;
    }

    public String getHeightAndWeigth() {
        return heightAndWeigth;
    }

    public void setHeightAndWeigth(String heightAndWeigth) {
        this.heightAndWeigth = heightAndWeigth;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }
}
