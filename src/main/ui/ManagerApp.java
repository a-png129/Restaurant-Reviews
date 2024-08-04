package ui;

import model.Review;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Manager;
import model.Restaurant;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// A class representing a restaurant manager application that allows the user
// to add restaurants and rate restaurants that have been added. 
// NOTE: the overarching structure of this class (particularly, methods involving 
// user input) is based on the FlashcardReviewer from lab 3.
// NOTE: methods relating to data persistence are modelled after JsonSerializationDemo 
// provided to us as an example for phase 2.
public class ManagerApp {
    private static final String JSON_STORE = "./data/manager.json";

    private Manager manager;
    private Restaurant selectedRestaurant;
    private Scanner scanner;
    private Boolean programRunning;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: constructs new manager application with starting values
    public ManagerApp() throws FileNotFoundException {
        printLineBreak();
        System.out.println("Welcome to the Restaurant Review Manager!");

        this.manager = new Manager(); 
        this.selectedRestaurant = null;
        this.scanner = new Scanner(System.in); 
        this.programRunning = true;
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);
        
        while (programRunning) {
            handleMainMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: displays and processes user inputs for the main menu
    private void handleMainMenu() {
        printLineBreak();
        System.out.println("Please select an option:");
        System.out.println("l: load manager from file");
        System.out.println("a: Add new restaurant");
        System.out.println("v: View restaurants");
        System.out.println("q: Quit application");
        printLineBreak();
        
        String input = scanner.nextLine();
        processMainMenu(input);
    }

    // MODIFIES: this
    // EFFECTS: processes user's input in main menu
    private void processMainMenu(String input) {
        switch (input) {
            case "l":
                loadManager();
                break;
            case "a":
                addNewRestaurant();
                break;
            case "v":
                displayAllRestaurants();
                break;
            case "q":
                quit();
                break;
            default:
                System.out.println("Invalid input. Please select one of the options.");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads manager from file
    private void loadManager() {
        try {
            manager = jsonReader.read();
            System.out.println("Loaded manager from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a new restaurant to the list of restaurants in manager
    private void addNewRestaurant() {
        printLineBreak();
        System.out.println("Restaurant name:");
        String name = scanner.nextLine();

        System.out.println("Restaurant address:");
        String address = scanner.nextLine();

        manager.addRestaurant(new Restaurant(name, address));
        printLineBreak();
        System.out.println("New restaurant added!");
    }

    // MODIFIES: this
    // EFFECTS: displays all restaurants in the list
    private void displayAllRestaurants() {
        displayGivenRestaurants(manager.getRestaurants());
    }

    // MODIFIES: this
    // EFFECTS: displays names and index number of given list of restaurants
    private void displayGivenRestaurants(List<Restaurant> restaurantsToView) {
        if (restaurantsToView.isEmpty()) {
            System.out.println("No restaurants to view.");
            return;
        }
        int index = 0;
        printLineBreak();
        for (Restaurant restaurant : restaurantsToView) {
            System.out.println("[" + String.valueOf(index) + "] " + restaurant.getName());
            index++;
        }
        handleViewingMenu(restaurantsToView);
    }

    // MODIFIES: this
    // EFFECTS: displays and processes user inputs for the viewing menu
    private void handleViewingMenu(List<Restaurant> currentlyViewedRs) {
        printLineBreak();
        System.out.println("Please select an option: ");
        System.out.println("f: filter view");
        System.out.println("s: select restaurant");
        System.out.println("b: back to main menu");
        printLineBreak();

        String input = scanner.nextLine();
        processViewingMenu(input, currentlyViewedRs);
    }

    // REQUIRES: currentlyViewedRs.size() > 0
    // MODIFIES: this
    // EFFECTS: processes user inputs for the viewing menu
    private void processViewingMenu(String input, List<Restaurant> currentlyViewedRs) {
        switch (input) {
            case "f":
                handleFilterMenu();
                break;
            case "s":
                selectRestaurant(currentlyViewedRs);
                break;
            case "b":
                return;
            default:
                System.out.println("Invalid input. Please select one of the options.");
        }
    }

    // MODIFIES: this
    // EFFECTS: displays and processes user inputs for the filter view menu
    private void handleFilterMenu() {
        printLineBreak();
        System.out.println("Please select an option: ");
        System.out.println("u: unreviewed restaurants");
        System.out.println("r: reviewed restaurants");
        printLineBreak();

        String input = scanner.nextLine();
        processFilterMenuCommands(input);
    }

    // MODIFIES: this
    // EFFECTS: processes user's input in the filter view menu
    private void processFilterMenuCommands(String input) {
        switch (input) {
            case "u":
                filterUnreviewed();
                break;
            case "r":
                filterReviewed();
                break;
            default:
                System.out.println("Invalid input. Please select one of the options.");
        }
    }

    // MODIFIES: this
    // EFFECTS: displays only restaurants that have not been reviewed 
    private void filterUnreviewed() {
        displayGivenRestaurants(manager.getUnreviewedRestaurants());
    }

    // MODIFIES: this
    // EFFECTS: displays only restaurants that have been reviewed
    private void filterReviewed() {
        displayGivenRestaurants(manager.getReviewedRestaurants());
    }

    // REQUIRES: currentlyViewedRs.size() > 0
    // MODIFIES: this
    // EFFECTS: selects a restaurant corresponding to inputted index, displays restaurant details
    private void selectRestaurant(List<Restaurant> currentlyViewedRs) {
        printLineBreak();
        System.out.println("Please enter the number of the restaurant you would like to select:");
        String input = scanner.nextLine();
        selectedRestaurant = currentlyViewedRs.get(Integer.valueOf(input));

        Review selectedReview = selectedRestaurant.getReview();

        printLineBreak();
        System.out.println(selectedRestaurant.getName());
        System.out.println(selectedRestaurant.getAddress());
        if (selectedRestaurant.isReviewed()) {
            System.out.println("Rating: " + selectedReview.getRating());
            System.out.println("Comments: " + selectedReview.getComments());
        }
        handleRestaurantMenu();
    }

    // MODIFIES: this
    // EFFECTS: displays and processes inputs for the restaurant menu
    private void handleRestaurantMenu() {
        printLineBreak();
        System.out.println("Please select an option: ");
        System.out.println("a: add review");
        System.out.println("d: delete review");
        System.out.println("r: return to main menu");
        printLineBreak();

        String input = scanner.nextLine();

        processRestaurantMenuCommands(input);
    }

    // MODIFIES: this
    // EFFECTS: processes inputs for the restaurant menu
    private void processRestaurantMenuCommands(String input) {
        switch (input) {
            case "a":
                addReview();
                break;
            case "d":
                deleteReview();
                break;
            case "r":
                return;
            default:
                System.out.println("Invalid input. Please select one of the options.");
        }
    }

    // MODIFIES: this
    // EFFECTS: creates new review for selectedRestaurant
    private void addReview() {
        printLineBreak();
        System.out.println("Rating out of 10:");
        String rating = scanner.nextLine();

        System.out.println("Additional comments:");
        String comments = scanner.nextLine();

        selectedRestaurant.addReview(Integer.valueOf(rating), comments);

        printLineBreak();
        System.out.println("New review added!");
    }

    // MODIFIES: this
    // EFFECTS: removes review from selectedRestaurant 
    private void deleteReview() {
        System.out.println("Are you sure you want to delete this review? (yes/no)");
        String input = scanner.nextLine();

        switch (input) {
            case "yes":
                selectedRestaurant.setReview(null);
                printLineBreak();
                System.out.println("Review deleted.");
                break;
            case "no":
                printLineBreak();
                System.out.println("No changes made.");
                break;
            default:
                System.out.println("Invalid input. Please select one of the options.");
        }
    }

    // MODIFIES: this
    // EFFECTS: marks the program as not running
    private void quit() {
        System.out.println("Would you like to save your manager before exiting? (yes/no)");
        String input = scanner.nextLine();

        switch (input) {
            case "yes":
                saveManager();
                break;
            case "no":
                break;
            default: 
                System.out.println("Invalid input. Please select one of the options.");
        }

        System.out.println("Exiting Restaurant Review Manager.");
        programRunning = false;
    }

    // MODIFIES: this
    // EFFECTS: saves manager to file
    private void saveManager() {
        try {
            jsonWriter.open();
            jsonWriter.write(manager);
            jsonWriter.close();
            System.out.println("Saved manager to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to find file " + JSON_STORE);
        }
    }

    // EFFECTS: prints out a line to act as a divider
    private void printLineBreak() {
        System.out.println("-----------------------------------");
    }
}
