package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Restaurant;

public class AddRestaurantGUI extends JFrame implements ActionListener {
    JFrame frame;
    JLabel nameLabel;
    JLabel locationLabel;
    JButton commitAddButton;
    JPanel panel;
    JTextField nameText;
    JTextField locationText;

    public AddRestaurantGUI() {
        super("Add Restaurant");
        nameLabel = new JLabel("Restaurant Name: ");
        locationLabel = new JLabel("Location: ");
        commitAddButton = new JButton("Add Restaurant");
        nameText = new JTextField();
        locationText = new JTextField();
        panel = new JPanel();

        commitAddButton.addActionListener(this); 

        panel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        panel.setLayout(new GridLayout(3, 2));
        panel.add(nameLabel);
        panel.add(nameText);
        panel.add(locationLabel);
        panel.add(locationText);
        panel.add(commitAddButton);

        add(panel, BorderLayout.CENTER);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); 
        pack();
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String restaurantName = nameText.getText();
        String restaurantLocation = nameText.getText();
        Restaurant restaurant = new Restaurant(restaurantName, restaurantLocation);
        frame.dispose();
    }

}
