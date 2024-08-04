package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.Restaurant;

// Represents the panel in ManagerGUI that displays the list of restaurants and handles actions for list
// NOTE: Majority of code relating to GUI is adapted from Java documentation
// https://docs.oracle.com/javase/tutorial/uiswing/components/componentlist.html
// and CPSC 210 example projects: SpaceInvaders, RobustTrafficLights.
public class ViewRestaurantsPanel extends JPanel implements ListSelectionListener, ActionListener {
    private JScrollPane listScroller;
    private DefaultListModel<String> listModel;
    private JList<String> restaurantList;
    private JButton selectBtn;

    private List<Restaurant> resBeingViewed;

    // EFFECTS: constructs the panel displaying list of restaurants
    public ViewRestaurantsPanel() {
        super();
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        scrollerSetUp();
        selectBtn = new JButton("View Restaurant");
        selectBtn.setEnabled(false);
        selectBtn.addActionListener(this);
        selectBtn.setActionCommand("select");

        add(listScroller);
        add(selectBtn);
    }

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

    // EFFECTS: processes selection event in restaurantList.
    // Enables selectBtn if a selection has been made, disables selectBtn if not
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
    public void selectRes() {
        int index = restaurantList.getSelectedIndex();
        Restaurant selRes = resBeingViewed.get(index);
        new RestaurantFrame(selRes);
    }

}
