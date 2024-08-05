package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Manager;
import model.Restaurant;

// Unit tests for the JsonReader class
// NOTE: classes and methods relating to data persistence are modelled after 
// JsonSerializationDemo provided to us as an example for phase 2.
public class JsonReaderTest extends JsonTest {
    JsonReader reader;
    Manager manager;

    @Test
    void testReaderInvalidFile() {
        reader = new JsonReader("./data/nonExistentFile.json");
        try {
            manager = reader.read();
            fail("IOException expected but not thrown");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testReaderEmptyManager() {
        reader = new JsonReader("./data/testReaderEmptyManager.json");
        try {
            manager = reader.read();
            assertEquals(0, manager.numRestaurants());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralManager() {
        reader = new JsonReader("./data/testReaderGeneralManager.json");
        try {
            manager = reader.read();
            List<Restaurant> restaurants = manager.getRestaurants();
            assertEquals(2, restaurants.size());
            checkRestaurant("restaurant 1", "1234 some street", restaurants.get(0));
            assertEquals(null, restaurants.get(0).getReview());
            checkRestaurant("restaurant 2", "5678 another address", restaurants.get(1));
            checkReview(9, "good", restaurants.get(1).getReview());
        } catch (IOException e) {
            fail("Couldn't read from file");
        } 
    }
}
