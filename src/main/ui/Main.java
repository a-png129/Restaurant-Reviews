package ui;

import java.io.FileNotFoundException;

// Main class to start the Manager application with the console UI. 
public class Main {

    // EFFECTS: starts the Manager application with the console UI.
    public static void main(String[] args) {
        try {
            new ManagerApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found.");
        }
    }
}
