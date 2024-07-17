package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestRestaurant {

    private Restaurant r1;
    private Review review1;

    @BeforeEach
    void runBefore() {
        r1 = new Restaurant("r1", "1234 street");
        review1 = new Review(9, "good");
    }

    @Test
    void testRestaurant() {
        assertEquals("r1", r1.getName());
        assertEquals("1234 street", r1.getAddress());
        assertEquals(null, r1.getReview());
    }

    @Test
    void testSetAddress() {
        assertEquals("1234 street", r1.getAddress());
    }

    @Test
    void testSetReview() {
        assertEquals(null, r1.getReview());
        r1.setReview(review1);
        assertEquals(review1, r1.getReview());
    }

    @Test
    // TODO
    void testAddReview() {
        
    }

}
