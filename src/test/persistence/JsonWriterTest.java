package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Manager;
import model.Restaurant;
import model.Review;

public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            Manager manager = new Manager();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyManager() {
        try {
            Manager manager = new Manager();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyManager.json");
            writer.open();
            writer.write(manager);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyManager.json");
            manager = reader.read();
            assertEquals(0, manager.numRestaurants());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralManager() {
        try {
            Manager manager = new Manager();
            Restaurant restaurant1 = new Restaurant("restaurant 1", "1234 some street");
            Restaurant restaurant2 = new Restaurant("restaurant 2", "5678 another address");
            manager.addRestaurant(restaurant1);
            manager.addRestaurant(restaurant2);
            restaurant2.addReview(9, "good");
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralManager.json");
            writer.open();
            writer.write(manager);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralManager.json");
            manager = reader.read();
            List<Restaurant> restaurants = manager.getRestaurants();
            Review review2 = restaurants.get(1).getReview();    // ask about this 
            assertEquals(2, restaurants.size());
            checkRestaurant("restaurant 1", "1234 some street", null, restaurants.get(0));
            checkRestaurant("restaurant 2", "5678 another address", review2, restaurants.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
