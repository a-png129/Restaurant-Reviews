package persistence;

import model.Restaurant;
import model.Review;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkRestaurant(String name, String address, Review review, Restaurant restaurant) {
        assertEquals(name, restaurant.getName());
        assertEquals(address, restaurant.getAddress());
        assertEquals(review, restaurant.getReview());
    }
}
