package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Manager;
import model.Restaurant;

// Unit tests for the JsonWriter class
// NOTE: classes and methods relating to data persistence are modelled after 
// JsonSerializationDemo provided to us as an example for phase 2.
public class JsonWriterTest extends JsonTest {
    Manager manager;
    JsonWriter writer;
    JsonReader reader;

    @BeforeEach
    void runBefore() {
        manager = new Manager();
    }

    @Test
    void testWriterInvalidFile() {
        try {
            writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected but not thrown");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testWriterEmptyManager() {
        try {
            writer = new JsonWriter("./data/testWriterEmptyManager.json");
            writer.open();
            writer.write(manager);
            writer.close();

            reader = new JsonReader("./data/testWriterEmptyManager.json");
            manager = reader.read();
            assertEquals(0, manager.numRestaurants());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralManager() {
        try {
            Restaurant restaurant1 = new Restaurant("restaurant 1", "1234 some street");
            Restaurant restaurant2 = new Restaurant("restaurant 2", "5678 another address");
            manager.addRestaurant(restaurant1);
            manager.addRestaurant(restaurant2);
            restaurant2.addReview(9, "good");

            writer = new JsonWriter("./data/testWriterGeneralManager.json");
            writer.open();
            writer.write(manager);
            writer.close();

            reader = new JsonReader("./data/testWriterGeneralManager.json");
            manager = reader.read();

            List<Restaurant> restaurants = manager.getRestaurants();
            assertEquals(2, restaurants.size());
            checkRestaurant("restaurant 1", "1234 some street", restaurants.get(0));
            assertEquals(null, restaurants.get(0).getReview());
            checkRestaurant("restaurant 2", "5678 another address", restaurants.get(1));
            checkReview(9, "good", restaurants.get(1).getReview());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }
}
