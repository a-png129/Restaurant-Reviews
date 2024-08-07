package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Unit tests for the Restaurant class
public class RestaurantTest {

    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Review review1;

    @BeforeEach
    void runBefore() {
        restaurant1 = new Restaurant("r1", "1234 street");
        restaurant2 = new Restaurant("r2", "2345 some address");
        review1 = new Review(9, "good");
    }

    @Test
    void testRestaurant() {
        assertEquals("r1", restaurant1.getName());
        assertEquals("1234 street", restaurant1.getAddress());
        assertEquals(null, restaurant1.getReview());
        assertEquals("r2", restaurant2.getName());
        assertEquals("2345 some address", restaurant2.getAddress());
        assertEquals(null, restaurant2.getReview()); 
    }

    @Test
    void testSetName() {
        restaurant1.setName("new restaurant");
        assertEquals("new restaurant", restaurant1.getName());
        restaurant2.setName("new name");
        assertEquals("new name", restaurant2.getName());
    }

    @Test
    void testSetAddress() {
        restaurant1.setAddress("345 new address");
        assertEquals("345 new address", restaurant1.getAddress());
        restaurant2.setAddress("492 different street");
        assertEquals("492 different street", restaurant2.getAddress());
    }

    @Test
    void testSetReview() {
        assertEquals(null, restaurant1.getReview());
        restaurant1.setReview(review1);
        assertEquals(review1, restaurant1.getReview());
    }

    @Test
    void testAddReview() {
        restaurant1.addReview(7, "okay");
        assertTrue(restaurant1.isReviewed());
        assertEquals(7, restaurant1.getReview().getRating());
        assertEquals("okay", restaurant1.getReview().getComments());

        restaurant1.addReview(8, "better");
        assertTrue(restaurant1.isReviewed());
        assertEquals(8, restaurant1.getReview().getRating());
        assertEquals("better", restaurant1.getReview().getComments());
    }

    @Test
    void testIsReviewed() {
        assertFalse(restaurant1.isReviewed());
        restaurant1.addReview(7, "okay");
        assertTrue(restaurant1.isReviewed());
        restaurant1.setReview(review1);
        assertTrue(restaurant1.isReviewed());
        restaurant1.setReview(null);
        assertFalse(restaurant1.isReviewed());
    }
}