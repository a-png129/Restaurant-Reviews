package ui;

// import java.io.FileNotFoundException;

// Main class to start the Manager application
public class Main {

    // EFFECTS: Starts the Manager application by initializing the UI 
    public static void main(String[] args) {
        // Starts the Manager application with the console-based UI.
        // try {
        //     new ManagerApp();
        // } catch (FileNotFoundException e) {
        //     System.out.println("Unable to run application: file not found.");
        // }

        // Starts the Manager application with the GUI
        new ManagerFrameGUI();
    }
}
