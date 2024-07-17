package model;

public class Restaurant {

    private String name;
    private String address;
    private Review review;

    // EFFECTS: constructs a new restaurant with given name and address, and no review
    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        this.review = null;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Review getReview() {
        return review;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public void addReview(int rating, String comments) {
        Review review = new Review(rating, comments);
        this.review = review;
    }
}
