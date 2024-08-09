package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.Manager;
import model.Restaurant;
import model.Event;
import model.EventLog;
import persistence.JsonReader;
import persistence.JsonWriter;

// Represents the main window for the Manager application
// NOTE: Majority of code relating to GUI is adapted from Java documentation
// https://docs.oracle.com/javase/tutorial/uiswing/components/componentlist.html
// and CPSC 210 example projects: SpaceInvaders, RobustTrafficLights.
public class ManagerGUI extends JFrame implements ActionListener, WindowListener {
    private static final String JSON_STORE = "./data/manager.json";

    private Manager manager;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private List<Restaurant> resToView;

    private JLabel welcomeMsg;
    private JButton addResBtn;
    private JButton filterBtn;
    private JButton loadBtn;
    private JButton saveBtn;
    private JPanel btnPanel;
    private Color yellow;
    private ViewRestaurantsPanelGUI listPanel;

    private JTextField nameText;
    private JTextField locationText;
    private JPanel addResPanel;

    private JRadioButton unreviewedBtn;
    private JRadioButton reviewedBtn;
    private JRadioButton allResBtn;
    private ButtonGroup filterBtnGroup;
    private JPanel filterPanel;

    // EFFECTS: constructs the main frame and sets up its components
    public ManagerGUI() {
        super("Restaurant Review Manager");
        initComponents();

        add(btnPanel, BorderLayout.WEST);
        add(listPanel, BorderLayout.EAST);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        addWindowListener(this);
        pack();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: instantiates main frame's components
    private void initComponents() {
        manager = new Manager();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        resToView = new ArrayList<>();

        yellow = new Color(252, 239, 180);
        welcomeMsg = new JLabel("Welcome to the Restaurant Review Manager!");
        btnSetUp();
        btnPanelSetUp();
        listPanel = new ViewRestaurantsPanelGUI();

        addResPanelSetUp();
        filterPanelSetUp();
    }

    // MODIFIES: this
    // EFFECTS: instantiates and sets up buttons
    private void btnSetUp() {
        addResBtn = new JButton("Add Restaurant");
        filterBtn = new JButton("Filter Options");
        loadBtn = new JButton("Load File");
        saveBtn = new JButton("Save File");

        addResBtn.setActionCommand("add");
        filterBtn.setActionCommand("filter");
        loadBtn.setActionCommand("load");
        saveBtn.setActionCommand("save");

        addResBtn.addActionListener(this);
        filterBtn.addActionListener(this);
        loadBtn.addActionListener(this);
        saveBtn.addActionListener(this);
    }

    // MODIFIES: this
    // EFFECTS: sets up button panel
    private void btnPanelSetUp() {
        btnPanel = new JPanel(new GridLayout(6, 1));
        btnPanel.setBackground(yellow);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        btnPanel.add(welcomeMsg);
        btnPanel.add(addResBtn);
        btnPanel.add(filterBtn);
        btnPanel.add(loadBtn);
        btnPanel.add(saveBtn);
    }

    // MODIFIES: this
    // EFFECTS: instantiates and sets up add restaurant panel
    private void addResPanelSetUp() {
        nameText = new JTextField(20);
        locationText = new JTextField(20);

        addResPanel = new JPanel(new GridLayout(2, 2));
        addResPanel.add(new JLabel("Restaurant Name:"));
        addResPanel.add(nameText);
        addResPanel.add(new JLabel("Location:"));
        addResPanel.add(locationText);
    }

    // MODIFIES: this
    // EFFECTS: instantiates and sets up filter view panel
    private void filterPanelSetUp() {
        filterBtnSetUp();

        filterPanel = new JPanel(new GridLayout(3, 1));
        filterPanel.add(unreviewedBtn);
        filterPanel.add(reviewedBtn);
        filterPanel.add(allResBtn);
    }

    // MODIFIES: this
    // EFFECTS: sets up buttons for filter menu
    private void filterBtnSetUp() {
        unreviewedBtn = new JRadioButton("Unreviewed");
        reviewedBtn = new JRadioButton("Reviewed");
        allResBtn = new JRadioButton("All Restaurants");

        unreviewedBtn.setActionCommand("unreviewed");
        reviewedBtn.setActionCommand("reviewed");
        allResBtn.setActionCommand("all");

        unreviewedBtn.addActionListener(this);
        reviewedBtn.addActionListener(this);
        allResBtn.addActionListener(this);

        filterBtnGroup = new ButtonGroup();
        filterBtnGroup.add(unreviewedBtn);
        filterBtnGroup.add(reviewedBtn);
        filterBtnGroup.add(allResBtn);
    }

    // MODIFIES: this
    // EFFECTS: processes and handles button events
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "add":
                addRestaurant();
                break;
            case "filter":
                filterView();
                break;
            case "load":
                loadManager();
                break;
            case "save":
                saveManager();
                break;
            case "unreviewed":
                resToView = manager.getUnreviewedRestaurants();
                break;
            case "reviewed":
                resToView = manager.getReviewedRestaurants();
                break;
            case "all":
                resToView = manager.getRestaurants();
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: displays and processes operation for adding a new restaurant
    private void addRestaurant() {
        addResPanelSetUp();
        int input = JOptionPane.showConfirmDialog(this, addResPanel,
                "Please Enter Restaurant Details:", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            manager.addRestaurant(new Restaurant(nameText.getText(), locationText.getText()));
            listPanel.displayRestaurants(manager.getRestaurants());
        }
    }

    // MODIFIES: this
    // EFFECTS: displays and processes operation for filtering list of restaurants
    private void filterView() {
        filterPanelSetUp();
        int input = JOptionPane.showConfirmDialog(this, filterPanel,
                "Please Select a Filter Option:", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            listPanel.displayRestaurants(resToView);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads manager from file
    private void loadManager() {
        try {
            int input = JOptionPane.showConfirmDialog(this, "Load Manager from " + JSON_STORE + " ?",
                    "Confirm Load", JOptionPane.OK_CANCEL_OPTION);
            if (input == JOptionPane.OK_OPTION) {
                manager = jsonReader.read();
                listPanel.displayRestaurants(manager.getRestaurants());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to read from file " + JSON_STORE,
                    "Loading incomplete", JOptionPane.WARNING_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: saves manager to file
    private void saveManager() {
        try {
            int input = JOptionPane.showConfirmDialog(this, "Save Manager to " + JSON_STORE + " ?",
                    "Confirm Save", JOptionPane.OK_CANCEL_OPTION);
            if (input == JOptionPane.OK_OPTION) {
                jsonWriter.open();
                jsonWriter.write(manager);
                jsonWriter.close();
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to find file " + JSON_STORE,
                    "Saving incomplete", JOptionPane.WARNING_MESSAGE);
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
    }

    // EFFECTS: prints out EventLog on exit
    @Override
    public void windowClosing(WindowEvent e) {
        EventLog el = EventLog.getInstance();
        for (Event event : el) {
            System.out.println("\n" + event.getDate());
            System.out.println(event.getDescription());
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

}
