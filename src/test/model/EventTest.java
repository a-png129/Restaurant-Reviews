package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// NOTE: EventTest class adapted from CPSC 210 AlarmSystem
/**
 * Unit tests for the Event class
 */
public class EventTest {
    private Event event;
    private Date date;
    private Event event2;
    private Event event3;
    private Event event4;

	// NOTE: these tests might fail if time at which line (2) below is executed
	// is different from time that line (1) is executed. Lines (1) and (2) must
	// run in same millisecond for this test to make sense and pass.

    @BeforeEach
    public void runBefore() {
        event = new Event("Added new restaurant"); // (1)
        date = Calendar.getInstance().getTime(); // (2)
        event2 = new Event("Added new restaurant");
        event3 = null;
        event4 = new Event("Added new review");
    }

    @Test
    public void testEvent() {
        assertEquals("Added new restaurant", event.getDescription());
        assertEquals(date.toString(), event.getDate().toString());
    }

    @Test
    public void testToString() {
        assertEquals(date.toString() + "\n" + "Added new restaurant", event.toString());
    }

    @Test
    public void testEquals() {
        assertTrue(event.equals(event2));
        assertFalse(event.equals(event3));
        assertFalse(event.equals(event4));
    }
}
