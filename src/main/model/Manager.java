package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;
import org.json.JSONArray;

import persistence.Writable;

// TODO add specs
public class Manager implements Writable {
    private List<Restaurant> restaurants;
    
    //
    public Manager() {
        this.restaurants = new ArrayList<>();
    }

    //
    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    // REQUIRES: restaurants is not empty (?)
    // EFFECTS: 
    public List<Restaurant> getUnreviewedRestaurants() {
        List<Restaurant> unreviewed = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (!restaurant.isReviewed()) {
                unreviewed.add(restaurant);
            }
        }
        return unreviewed;
    }

    //
    public List<Restaurant> getReviewedRestaurants() {
        List<Restaurant> reviewed = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (restaurant.isReviewed()) {
                reviewed.add(restaurant);
            }
        }
        return reviewed;
    }

    //
    public int numRestaurants() {
        return restaurants.size();
    }


    // EFFECTS: returns list of restaurants in the manager
    public List<Restaurant> getRestaurants() {
        return restaurants;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("restaurants", restaurantsToJson());
        return json;
    }

    // 
    private JSONArray restaurantsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Restaurant r : restaurants) {
            jsonArray.put(r.toJson());
        }

        return jsonArray;
    }

}
