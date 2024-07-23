package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Manager;
import model.Restaurant;
import model.Review;

public class JsonReaderTest extends JsonTest{

    @Test
    void testReaderInvalidFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Manager manager = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyManager() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyManager.json");
        try {
            Manager manager = reader.read();
            assertEquals(0, manager.numRestaurants());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralManager() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralManager.json");
        try {
            Manager manager = reader.read();
            List<Restaurant> restaurants = manager.getRestaurants();
            Review review2 = restaurants.get(1).getReview();
            assertEquals(2, restaurants.size());
            checkRestaurant("restaurant 1", "1234 some street", null, restaurants.get(0));
            checkRestaurant("restaurant 2", "5678 another address", review2, restaurants.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        } 
    }
}
