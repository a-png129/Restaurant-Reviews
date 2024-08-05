package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Unit tests for the Manager class
public class ManagerTest {
    private Manager manager;
    private Restaurant restaurant1;
    private Restaurant restaurant2;

    @BeforeEach
    void runBefore() {
        manager = new Manager();
        restaurant1 = new Restaurant("McDonald's", "123 address");
        restaurant2 = new Restaurant("Tim Horton's", "456 street");
    }

    @Test
    void testManager() {
        List<Restaurant> emptyList = new ArrayList<>();
        assertEquals(emptyList, manager.getRestaurants());
        assertEquals(0, manager.numRestaurants());
    }

    @Test
    void testAddRestaurant() {
        List<Restaurant> addedRestaurants = new ArrayList<>();

        manager.addRestaurant(restaurant1);
        addedRestaurants.add(restaurant1);
        assertEquals(addedRestaurants, manager.getRestaurants());
        assertEquals(1, manager.numRestaurants());

        manager.addRestaurant(restaurant2);
        addedRestaurants.add(restaurant2);
        assertEquals(addedRestaurants, manager.getRestaurants());
        assertEquals(2, manager.numRestaurants());
    }

    @Test
    void testGetUnreviewedRestaurants() {
        List<Restaurant> unreviewed = new ArrayList<>();

        manager.addRestaurant(restaurant1);
        restaurant1.addReview(2, "bad");
        assertEquals(unreviewed, manager.getUnreviewedRestaurants());

        manager.addRestaurant(restaurant2);
        unreviewed.add(restaurant2);
        assertEquals(unreviewed, manager.getUnreviewedRestaurants());
    }

    @Test
    void testGetReviewedRestaurants() {
        List<Restaurant> reviewed = new ArrayList<>();

        manager.addRestaurant(restaurant1);
        assertEquals(reviewed, manager.getReviewedRestaurants());

        manager.addRestaurant(restaurant2);
        restaurant2.addReview(5, "okay");
        reviewed.add(restaurant2);
        assertEquals(reviewed, manager.getReviewedRestaurants());
    }

    @Test
    void testNumRestaurants() {
        assertEquals(0, manager.numRestaurants());
        manager.addRestaurant(restaurant1);
        assertEquals(1, manager.numRestaurants());
        manager.addRestaurant(restaurant2);
        restaurant2.addReview(4, "not good");
        assertEquals(2, manager.numRestaurants());
    }
}
