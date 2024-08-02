package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import model.Manager;
import model.Restaurant;

public class ManagerGUI extends JFrame implements ActionListener {
    private JLabel welcomeMsg;

    private JButton addResBtn;
    private JButton filterViewBtn;
    private JButton loadBtn;
    private JButton viewResBtn;

    private JPanel btnPanel;
    private ViewRestaurantsGUI listPanel;

    private Manager manager;

    public static void main(String[] args) {
        new ManagerGUI();
    }

    public ManagerGUI() {
        super("Restaurant Review Manager");
        initComponents();
        buttonPanelSetUp();

        add(btnPanel, BorderLayout.NORTH);
        add(listPanel, BorderLayout.SOUTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // pop up window w/ option to save to file
        pack();
        setVisible(true);
    }

    private void initComponents() {
        manager = new Manager();
        welcomeMsg = new JLabel("Welcome to the Restaurant Review Manager!");
        buttonSetUp();
        btnPanel = new JPanel();
        listPanel = new ViewRestaurantsGUI();
    }

    private void buttonSetUp() {
        addResBtn = new JButton("Add Restaurant");
        filterViewBtn = new JButton("Filter View");
        loadBtn = new JButton("Load File");
        viewResBtn = new JButton("View Restaurants");

        addResBtn.setActionCommand("add");
        filterViewBtn.setActionCommand("filter");
        loadBtn.setActionCommand("load");
        viewResBtn.setActionCommand("view");

        addResBtn.addActionListener(this); // learn how action listener works
        filterViewBtn.addActionListener(this);
        loadBtn.addActionListener(this);
        viewResBtn.addActionListener(this);
    }

    private void buttonPanelSetUp() {
        btnPanel.setBackground(Color.LIGHT_GRAY);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 200, 50, 200));
        btnPanel.setLayout(new GridLayout(5, 1));
        btnPanel.add(welcomeMsg);
        btnPanel.add(addResBtn);
        btnPanel.add(filterViewBtn);
        btnPanel.add(loadBtn);
        btnPanel.add(viewResBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if ("add".equals(e.getActionCommand())) {
            addRestaurant();
        } else if ("filter".equals(e.getActionCommand())) {
            // implement filter
        } else if ("load".equals(e.getActionCommand())) {
            // implement load
        } else if ("view".equals(e.getActionCommand())) {
            listPanel.displayRestaurants(manager.getRestaurants());
        }
    }

    private void addRestaurant() {
        JTextField nameText = new JTextField(20);
        JTextField locationText = new JTextField(20);

        JPanel addResPanel = new JPanel();
        addResPanel.add(new JLabel("Restaurant Name:"));
        addResPanel.add(nameText);
        addResPanel.add(new JLabel("Location:"));
        addResPanel.add(locationText);

        int input = JOptionPane.showConfirmDialog(null, addResPanel,
                "Please Enter Restaurant Details", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            manager.addRestaurant(new Restaurant(nameText.getText(), locationText.getText()));
        }
    }

}
