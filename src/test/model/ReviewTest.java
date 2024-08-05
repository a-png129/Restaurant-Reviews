package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Unit tests for the Review class
public class ReviewTest {
    
    private Review r1;
    private Review r2;

    @BeforeEach
    void runBefore() {
        r1 = new Review(0, "bad");
        r2 = new Review(5, "mid");
    }

    @Test
    void testReview() {
        assertEquals(0, r1.getRating());
        assertEquals("bad", r1.getComments());
        assertEquals(5, r2.getRating());
        assertEquals("mid", r2.getComments());
    }

    @Test
    void testSetRating() {
        r1.setRating(9);
        assertEquals(9, r1.getRating());
        r2.setRating(10);
        assertEquals(10, r2.getRating());
        r2.setRating(0);
        assertEquals(0, r2.getRating());
    }

    @Test
    void testSetComments() {
        r1.setComments("better now");
        assertEquals("better now", r1.getComments());
        r2.setComments("perfect");
        assertEquals("perfect", r2.getComments());
        r2.setComments("got worse");
        assertEquals("got worse", r2.getComments());
    }
}
