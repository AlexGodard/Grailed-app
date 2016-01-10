package me.godard.grailed_app.models;

import java.util.ArrayList;
import java.util.Date;

/**
 * Created by alexgodard on 7/20/15.
 */
public class Listing {

    public static class Designer {
        private String name;
        private int id;

        public Designer(String name){
            this.name = name;
        }

        public Designer(int id, String name){
            this.id = id;
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }

    public Listing(){
        priceDrops = new ArrayList<Integer>();
        photos = new ArrayList<String>();
        comments = new ArrayList<Comment>();
    }

    private int id;
    private String title;
    private Date createdAt;
    private int price;
    private String description;
    private String size;
    private String elapsedTime;
    private String bumpedTime;
    private String category;
    private Date soldAt;
    private ArrayList<Integer> priceDrops;
    private boolean isSold;
    private Date priceUpdatedAt;
    private String coverPhoto;
    private String retinaCoverPhoto;
    private String prettyPath;
    private Designer designer;
    private String shippingTo;
    private int shippingPrice;
    private int addedToFittingRoomCount;
    private boolean canMakeOffer;
    private boolean canBuyNow;
    private boolean canAskQuestion;
    private ArrayList<Comment> comments;
    private User seller;
    private ArrayList<String> photos;
    private double itemAsDescribedScore;
    private double fastShipperScore;
    private double communicationScore;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Date getSoldAt() {
        return soldAt;
    }

    public void setSoldAt(Date soldAt) {
        this.soldAt = soldAt;
    }

    public ArrayList<Integer> getPriceDrops() {
        return priceDrops;
    }

    public void setPriceDrops(ArrayList<Integer> priceDrops) {
        this.priceDrops = priceDrops;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setIsSold(boolean dropped) {
        this.isSold = isSold;
    }

    public Date getPriceUpdatedAt() {
        return priceUpdatedAt;
    }

    public void setPriceUpdatedAt(Date priceUpdatedAt) {
        this.priceUpdatedAt = priceUpdatedAt;
    }

    public String getCoverPhoto() {
        return coverPhoto;
    }

    public void setCoverPhoto(String coverPhoto) {
        this.coverPhoto = coverPhoto;
    }

    public String getRetinaCoverPhoto() {
        return retinaCoverPhoto;
    }

    public void setRetinaCoverPhoto(String retinaCoverPhoto) {
        this.retinaCoverPhoto = retinaCoverPhoto;
    }

    public String getPrettyPath() {
        return prettyPath;
    }

    public void setPrettyPath(String prettyPath) {
        this.prettyPath = prettyPath;
    }

    public Designer getDesigner() {
        return designer;
    }

    public void setDesigner(Designer designer) {
        this.designer = designer;
    }

    public String getShippingTo() {
        return shippingTo;
    }

    public void setShippingTo(String shippingTo) {
        this.shippingTo = shippingTo;
    }

    public int getShippingPrice() {
        return shippingPrice;
    }

    public void setShippingPrice(int shippingPrice) {
        this.shippingPrice = shippingPrice;
    }

    public int getAddedToFittingRoomCount() {
        return addedToFittingRoomCount;
    }

    public void setAddedToFittingRoomCount(int addedToFittingRoomCount) {
        this.addedToFittingRoomCount = addedToFittingRoomCount;
    }

    public boolean isCanMakeOffer() {
        return canMakeOffer;
    }

    public void setCanMakeOffer(boolean canMakeOffer) {
        this.canMakeOffer = canMakeOffer;
    }

    public boolean isCanBuyNow() {
        return canBuyNow;
    }

    public void setCanBuyNow(boolean canBuyNow) {
        this.canBuyNow = canBuyNow;
    }

    public boolean isCanAskQuestion() {
        return canAskQuestion;
    }

    public void setCanAskQuestion(boolean canAskQuestion) {
        this.canAskQuestion = canAskQuestion;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public void setComments(ArrayList<Comment> comments) {
        this.comments = comments;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public ArrayList<String> getPhotos() {
        return photos;
    }

    public void setPhotos(ArrayList<String> photos) {
        this.photos = photos;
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

    public String getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(String elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public String getBumpedTime() {
        return bumpedTime;
    }

    public void setBumpedTime(String bumpedTime) {
        this.bumpedTime = bumpedTime;
    }
}

