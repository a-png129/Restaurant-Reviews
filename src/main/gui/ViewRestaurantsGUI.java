package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.Restaurant;

public class ViewRestaurantsGUI extends JPanel implements ListSelectionListener, ActionListener {
    private JScrollPane listScroller;
    private DefaultListModel<String> listModel;
    private JList<String> restaurantList;
    private JButton selectBtn;

    public ViewRestaurantsGUI() {
        super();
        setBorder(BorderFactory.createEmptyBorder(50, 100, 100, 100));

        listModel = new DefaultListModel<>();

        restaurantList = new JList<>(listModel);
        restaurantList.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        restaurantList.setLayoutOrientation(JList.VERTICAL);
        restaurantList.addListSelectionListener(this);

        listScroller = new JScrollPane(restaurantList);
        listScroller.setPreferredSize(new Dimension(300, 200));
        add(listScroller);

        selectBtn = new JButton("Select Restaurant");
        selectBtn.addActionListener(this);
        add(selectBtn);
    }

    // EFFECTS: displays all restaurants in manager's list of restaurants
    public void displayRestaurants(List<Restaurant> resToView) {
        listModel.clear();
        if (!resToView.isEmpty()) {
            for (Restaurant r : resToView) {
                String name = r.getName();
                listModel.addElement(name);
            }  
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {

            if (restaurantList.getSelectedIndex() == -1) {
            //No selection, disable select button.
                selectBtn.setEnabled(false);
    
            } else {
            //Selection, enable the select button.
                selectBtn.setEnabled(true);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

}
