package model;

import org.json.JSONObject;

import persistence.Writable;

// A class representing a review for a restaurant with a rating and comments
public class Review implements Writable {
    
    private int rating;
    private String comments;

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
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("rating", rating);
        json.put("comments", comments);
        return json;
    }
}
