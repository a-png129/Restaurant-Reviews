package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;
import org.json.JSONArray;

import persistence.Writable;

// A class representing a restaurant manager that keeps track of a list of restaurants
public class Manager implements Writable {
    private List<Restaurant> restaurants;
    
    // EFFECTS: constructs a new manager with an empty list of restaurants
    public Manager() {
        this.restaurants = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds the given restaurant to the manager's restaurants
    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);

        EventLog.getInstance().logEvent(new Event("Added restaurant: " + restaurant.getName() + "."));
    }

    // EFFECTS: returns the unreviewed restaurants in restaurants
    public List<Restaurant> getUnreviewedRestaurants() {
        List<Restaurant> unreviewed = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (!restaurant.isReviewed()) {
                unreviewed.add(restaurant);
            }
        }
        EventLog.getInstance().logEvent(new Event("Returned unreviewed restaurants to view."));
        return unreviewed;
    }

    // EFFECTS: returns the reviewed restaurants in restaurants
    public List<Restaurant> getReviewedRestaurants() {
        List<Restaurant> reviewed = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if (restaurant.isReviewed()) {
                reviewed.add(restaurant);
            }
        }
        EventLog.getInstance().logEvent(new Event("Returned reviewed restaurants to view."));
        return reviewed;
    }

    // EFFECTS: returns the number of restaurants in restaurants
    public int numRestaurants() {
        return restaurants.size();
    }

    // EFFECTS: returns all restaurants in restaurants 
    public List<Restaurant> getRestaurants() {
        EventLog.getInstance().logEvent(new Event("Returned all restaurants to view."));
        return restaurants;
    }

    // NOTE: adapted from CPSC 210 JsonSerializationDemo 
    // EFFECTS: returns this manager's restaurants list as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("restaurants", restaurantsToJson());
        return json;
    }

    // NOTE: adapted from CPSC 210 JsonSerializationDemo 
    // EFFECTS: returns each restaurant in this manager as a JSON array
    private JSONArray restaurantsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Restaurant r : restaurants) {
            jsonArray.put(r.toJson());
        }

        return jsonArray;
    }

}
