package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReviewTest {
    
    private Review r1;
    private Review r2;

    @BeforeEach
    void runBefore() {
        r1 = new Review(0, "bad");
        r2 = new Review(5, "mid");
    }

    @Test
    void testSetRating() {
        r1.setRating(9);
        assertEquals(9, r1.getRating());
    }

    @Test
    void testSetComments() {
        r1.setComments("better now");
        assertEquals("better now", r1.getComments());
    }
}
