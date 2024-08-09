package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.Restaurant;

// Represents the panel in ManagerGUI that displays the list of restaurants and handles actions for list
// NOTE: Majority of code relating to GUI is adapted from Java documentation
// https://docs.oracle.com/javase/tutorial/uiswing/components/componentlist.html
// and CPSC 210 example projects: SpaceInvaders, RobustTrafficLights.
public class ViewRestaurantsPanelGUI extends JPanel implements ListSelectionListener, ActionListener {
    private Color lightYellow;
    private JButton selectBtn;
    
    private DefaultListModel<String> listModel;
    private JList<String> restaurantList;
    private JScrollPane listScroller;

    private List<Restaurant> resBeingViewed;

    // EFFECTS: constructs the panel displaying list of restaurants
    public ViewRestaurantsPanelGUI() {
        super();
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        lightYellow = new Color(253, 248, 225);
        setBackground(lightYellow);

        scrollerSetUp();
        btnSetUp();

        add(listScroller);
        add(selectBtn);

        resBeingViewed = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: sets up listScroller with an empty restaurantList
    private void scrollerSetUp() {
        listModel = new DefaultListModel<>();

        restaurantList = new JList<>(listModel);
        restaurantList.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        restaurantList.setLayoutOrientation(JList.VERTICAL);
        restaurantList.addListSelectionListener(this);

        listScroller = new JScrollPane(restaurantList);
        listScroller.setPreferredSize(new Dimension(300, 200));
    }

    // MODIFIES: this
    // EFFECTS: sets up button to select and view a restaurant
    private void btnSetUp() {
        selectBtn = new JButton("View Restaurant");
        selectBtn.setEnabled(false);
        selectBtn.addActionListener(this);
        selectBtn.setActionCommand("select");
    }

    // MODIFIES: this
    // EFFECTS: displays given list of restaurants
    public void displayRestaurants(List<Restaurant> resToView) {
        listModel.clear();
        if (!resToView.isEmpty()) {
            for (Restaurant r : resToView) {
                String name = r.getName();
                listModel.addElement(name);
            }  
        }
        resBeingViewed = resToView;
    }

    // MODIFIES: this
    // EFFECTS: processes selection event in restaurantList.
    // Enables selectBtn if a selection has been made, disables selectBtn otherwise
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {
            if (restaurantList.getSelectedIndex() != -1) {
                selectBtn.setEnabled(true);
            } else {
                selectBtn.setEnabled(false);
            }
        }
    }

    // EFFECTS: processes and handles selectBtn button event
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "select":
                selectRes();
                break;
        }
    }

    // EFFECTS: handles operation for selecting and viewing a restaurant's information
    private void selectRes() {
        int index = restaurantList.getSelectedIndex();
        Restaurant selRes = resBeingViewed.get(index);
        new RestaurantGUI(selRes);
    }

}
