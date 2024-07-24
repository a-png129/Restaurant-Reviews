package persistence;

import model.Restaurant;
import model.Review;

import static org.junit.jupiter.api.Assertions.assertEquals;

// a super class to JsonWriterTest and JsonReaderTest that provides methods 
// to check equality for Restaurant and for Review
// NOTE: classes and methods relating to data persistence are modelled after 
// JsonSerializationDemo provided to us as an example for phase 2.
public class JsonTest {
    protected void checkRestaurant(String name, String address, Restaurant restaurant) {
        assertEquals(name, restaurant.getName());
        assertEquals(address, restaurant.getAddress());
    }

    protected void checkReview(int rating, String comments, Review review) {
        assertEquals(rating, review.getRating());
        assertEquals(comments, review.getComments());
    }
}
