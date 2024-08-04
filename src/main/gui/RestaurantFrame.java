package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import model.Restaurant;
import model.Review;

public class RestaurantFrame extends JFrame implements ActionListener, ChangeListener {
    static final int RATING_MIN = 0;
    static final int RATING_MAX = 10;
    static final int RATING_INIT = 5;
    private int givenRating;

    private Restaurant restaurant;

    private JPanel panel;
    private JLabel nameLabel;
    private JLabel locationLabel;
    private JButton addReviewBtn;
    private JButton changeReviewBtn;

    private JPanel addReviewPanel;
    private JTextField commentsText;

    // EFFECTS: represents pop-up frame displaying a restaurant's information and
    // handles
    // actions for restaurant
    public RestaurantFrame(Restaurant selectedRes) {
        super("Restaurant Details");
        this.restaurant = selectedRes;
        initComponents();
        panelSetUp();
        add(panel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        if (restaurant.isReviewed()) {
            Review review = restaurant.getReview();
            JLabel rating = new JLabel("Rating: " + review.getRating() + "/10");
            JLabel comments = new JLabel("Comments: " + review.getComments());
            panel.add(rating);
            panel.add(comments);
        }

        pack();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: initializes components of frame
    private void initComponents() {
        panel = new JPanel(new GridLayout(6, 1));
        nameLabel = new JLabel("Name: " + restaurant.getName());
        locationLabel = new JLabel("Location: " + restaurant.getAddress());
        addReviewBtn = new JButton("Add Review");
        addReviewBtn.setActionCommand("add");
        addReviewBtn.addActionListener(this);
        changeReviewBtn = new JButton("Change Review");
        changeReviewBtn.setActionCommand("change");
        changeReviewBtn.addActionListener(this);
    }

    // MODIFIES: this
    // EFFECTS: sets up restaurant panel
    private void panelSetUp() {
        panel.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));
        panel.add(nameLabel);
        panel.add(locationLabel);
        if (restaurant.isReviewed()) {
            panel.add(changeReviewBtn);
        } else {
            panel.add(addReviewBtn);
        }
    }

    // EFFECTS: processes and handles button events
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "add":
                addReview();
                break;
            case "change":
                changeReview();
                break;
        }
    }

    // EFFECTS: displays and processes operation for writing a review for a restaurant
    public void addReview() {
        constructAddReviewPanel();

        int input = JOptionPane.showConfirmDialog(this, addReviewPanel,
                "Please Enter Restaurant Details", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            restaurant.addReview(givenRating, commentsText.getText());
        }
    }

    // EFFECTS: constructs and sets up panel for adding a review to a restaurant
    private void constructAddReviewPanel() {
        addReviewPanel = new JPanel(new GridLayout(2, 2));

        JSlider rating = new JSlider(JSlider.HORIZONTAL,
                RATING_MIN, RATING_MAX, RATING_INIT);
        rating.addChangeListener(this);
        rating.setMajorTickSpacing(2);
        rating.setMinorTickSpacing(1);
        rating.setPaintTicks(true);
        rating.setPaintLabels(true);

        commentsText = new JTextField(20);

        addReviewPanel.add(new JLabel("Rating out of 10:"));
        addReviewPanel.add(rating);
        addReviewPanel.add(new JLabel("Comments:"));
        addReviewPanel.add(commentsText);
    }

    // EFFECTS: displays and processes operation for changing an existing review
    private void changeReview() {
        constructChangeReviewPanel();

        int input = JOptionPane.showConfirmDialog(this, addReviewPanel,
                "Please Enter Restaurant Details", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            restaurant.addReview(givenRating, commentsText.getText());
        }
    }

    private void constructChangeReviewPanel() {
        addReviewPanel = new JPanel(new GridLayout(2, 2));

        JSlider rating = new JSlider(JSlider.HORIZONTAL,
                RATING_MIN, RATING_MAX, restaurant.getReview().getRating());
        rating.addChangeListener(this);
        rating.setMajorTickSpacing(2);
        rating.setMinorTickSpacing(1);
        rating.setPaintTicks(true);
        rating.setPaintLabels(true);

        commentsText = new JTextField(20);
        commentsText.setText(restaurant.getReview().getComments());

        addReviewPanel.add(new JLabel("Rating out of 10:"));
        addReviewPanel.add(rating);
        addReviewPanel.add(new JLabel("Comments:"));
        addReviewPanel.add(commentsText);
    }

    // EFFECTS: processes and handles JSlider events for rating slider
    @Override
    public void stateChanged(ChangeEvent e) {
        JSlider source = (JSlider) e.getSource();
        if (!source.getValueIsAdjusting()) {
            givenRating = (int) source.getValue();
        }
    }
}
