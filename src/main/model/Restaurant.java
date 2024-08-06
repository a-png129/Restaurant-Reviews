package model;

import org.json.JSONObject;

import persistence.Writable;

// A class representing a restaurant with a name, address, and a slot for a review 
// NOTE: methods relating to data persistence are modelled after JsonSerializationDemo 
// provided to us as an example for phase 2.
public class Restaurant implements Writable {
    private String name;
    private String address;
    private Review review;

    // EFFECTS: constructs a new restaurant with given name and address, and no review
    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        this.review = null;
    }

    // REQUIRES: rating is an int value from [0, 10]
    // MODIFIES: this
    // EFFECTS: adds a new review to the restaurant with the given rating and comments
    public void addReview(int rating, String comments) {
        if (this.review == null) {
            EventLog.getInstance().logEvent(new Event("Added new review for: " + name + "."));
        } else {
            EventLog.getInstance().logEvent(new Event("Modified review for: " + name + "."));
        }
        Review newReview = new Review(rating, comments);
        this.review = newReview;
    }

    // EFFECTS: returns true if the restaurant has a review, and false if not
    public Boolean isReviewed() {
        return (this.review != null);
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

    @Override
    // EFFECTS: returns this restaurant as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("address", address);
        if (review != null) {
            json.put("review", review.toJson());
        } 
        return json;
    }
}