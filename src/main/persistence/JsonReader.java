package persistence;

import model.Manager;
import model.Restaurant;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads manager from JSON data stored in file
// NOTE: classes and methods relating to data persistence are modelled after 
// JsonSerializationDemo provided to us as an example for phase 2.
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads manager from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Manager read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseManager(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses manager from JSON object and returns it
    private Manager parseManager(JSONObject jsonObject) {
        Manager manager = new Manager();
        addRestaurants(manager, jsonObject);
        return manager;
    }

    // MODIFIES: manager
    // EFFECTS: parses restaurants from JSON object and adds them to manager
    private void addRestaurants(Manager manager, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("restaurants");
        for (Object json : jsonArray) {
            JSONObject nextRestaurant = (JSONObject) json;
            addRestaurant(manager, nextRestaurant);
        }
    }

    // MODIFIES: manager
    // EFFECTS: parses restaurant from JSON object and adds it to manager
    private void addRestaurant(Manager manager, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String address = jsonObject.getString("address");
        Restaurant restaurant = new Restaurant(name, address);
        if (jsonObject.has("review")) {
            addReview(restaurant, jsonObject);
        } else {
            restaurant.setReview(null);
        }
        manager.addRestaurant(restaurant);
    }

    // MODIFIES: restaurant
    // EFFECTS: parses review from JSON object and adds it to restaurant
    private void addReview(Restaurant restaurant, JSONObject jsonObject) {
        JSONObject review = jsonObject.getJSONObject("review");
        int rating = review.getInt("rating");
        String comments = review.getString("comments");
        restaurant.addReview(rating, comments);
    }
}
