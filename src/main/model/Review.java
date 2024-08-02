package model;

import org.json.JSONObject;

import persistence.Writable;

// A class representing a restaurant review with a rating and comments
// NOTE: methods relating to data persistence are modelled after JsonSerializationDemo 
// provided to us as an example for phase 2.
public class Review implements Writable {
    private int rating;
    private String comments;

    // REQUIRES: rating is an int value from [0, 10]
    // EFFECTS: constructs a new review with the given rating and comments 
    public Review(int rating, String comments) {
        this.rating = rating;
        this.comments = comments;
    }

    public int getRating() {
        return rating;
    }

    public String getComments() {
        return comments;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    // EFFECTS: returns this review as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("rating", rating);
        json.put("comments", comments);
        return json;
    }
}
