package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RestaurantTest {

    private Restaurant restaurant1;
    private Review review1;

    @BeforeEach
    void runBefore() {
        restaurant1 = new Restaurant("r1", "1234 street");
        review1 = new Review(9, "good");
    }

    @Test
    void testRestaurant() {
        assertEquals("r1", restaurant1.getName());
        assertEquals("1234 street", restaurant1.getAddress());
        assertEquals(null, restaurant1.getReview());
    }

    @Test
    void testSetName() {
        restaurant1.setName("new restaurant");
        assertEquals("new restaurant", restaurant1.getName());
    }

    @Test
    void testSetAddress() {
        restaurant1.setAddress("345 new address");
        assertEquals("345 new address", restaurant1.getAddress());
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
