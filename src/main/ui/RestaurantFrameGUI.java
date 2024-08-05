package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import model.Restaurant;
import model.Review;

// Represents the window that displays the information for a selected restaurant
// NOTE: Majority of code relating to GUI is adapted from Java documentation
// https://docs.oracle.com/javase/tutorial/uiswing/components/componentlist.html
// and CPSC 210 example projects: SpaceInvaders, RobustTrafficLights.
public class RestaurantFrameGUI extends JFrame implements ActionListener, ChangeListener {
    private static final int RATING_MIN = 0;
    private static final int RATING_MAX = 10;
    private static final int RATING_INIT = 5;
    private static final String FILE_DIR = System.getProperty("user.dir");
    private static final String FILE_SEP = System.getProperty("file.separator");
    private int ratingInput;

    private Restaurant restaurant;
    private Review review;

    private JLabel nameLabel;
    private JLabel locationLabel;
    private JLabel ratingLabel;
    private ImageIcon starImg;
    private JLabel imgLabel;
    private JLabel commentsLabel;
    private JButton addReviewBtn;
    private JButton changeReviewBtn;
    private Color yellow;
    private JPanel restaurantPanel;

    private JPanel inputReviewPanel;
    private JSlider ratingSlider;
    private JTextField commentsText;

    // EFFECTS: represents pop-up frame displaying a restaurant's information and
    // handles actions for that restaurant
    public RestaurantFrameGUI(Restaurant selectedRes) {
        super("Restaurant Details");
        this.restaurant = selectedRes;
        this.review = selectedRes.getReview();
        initComponents();
        add(restaurantPanel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        pack();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: initializes components of frame
    private void initComponents() {
        ratingInput = RATING_INIT;
        nameLabel = new JLabel("Name: " + restaurant.getName());
        locationLabel = new JLabel("Location: " + restaurant.getAddress());
        ratingLabel = new JLabel();
        starImg = new ImageIcon();
        imgLabel = new JLabel();
        commentsLabel = new JLabel();

        addReviewBtn = new JButton("Add Review");
        addReviewBtn.setActionCommand("add");
        addReviewBtn.addActionListener(this);

        changeReviewBtn = new JButton("Change Review");
        changeReviewBtn.setActionCommand("change");
        changeReviewBtn.addActionListener(this);

        resPanelSetUp();
        reviewPanelSetUp();
    }

    // NOTE: adapted from https://www.youtube.com/watch?v=ntirmRhy6Fw&t=7s
    // MODIFIES: this
    // EFFECTS: sets up restaurant panel
    private void resPanelSetUp() {
        yellow = new Color(252, 239, 180);
        restaurantPanel = new JPanel(new GridLayout(6, 1));
        restaurantPanel.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));
        restaurantPanel.setBackground(yellow);

        restaurantPanel.add(nameLabel);
        restaurantPanel.add(locationLabel);
        if (restaurant.isReviewed()) {
            reviewedResSetUp();
        } else {
            restaurantPanel.add(addReviewBtn);
        }
    }

    // MODIFIES: this
    // EFFECTS: panel set up for the review component of a restaurant
    private void reviewedResSetUp() {
        ratingLabel.setText("Rating: " + review.getRating() + "/10");
        try {
            starImg = new ImageIcon(starImgFile());
            imgLabel = new JLabel(starImg);
        } catch (Exception e) {
            System.out.println("starImg could not be found.");
        }
        commentsLabel.setText("Comments: " + review.getComments());
        restaurantPanel.add(ratingLabel);
        restaurantPanel.add(imgLabel);
        restaurantPanel.add(commentsLabel);
        restaurantPanel.add(changeReviewBtn);
    }

    // NOTE: adapted from CPSC 210 RobustTrafficLights example
    // EFFECTS: returns corresponding starImg's file name
    private String starImgFile() {
        String loc = FILE_DIR + FILE_SEP + "images" + FILE_SEP;
        return loc + review.getRating() + "star.png";
    }

    // MODIFIES: this
    // EFFECTS: initializes and sets up default review panel
    private void reviewPanelSetUp() {
        inputReviewPanel = new JPanel(new GridLayout(2, 2));

        ratingSlider = new JSlider(JSlider.HORIZONTAL,
                RATING_MIN, RATING_MAX, RATING_INIT);
        ratingSlider.addChangeListener(this);
        ratingSlider.setMajorTickSpacing(2);
        ratingSlider.setMinorTickSpacing(1);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setPaintLabels(true);

        commentsText = new JTextField(20);

        inputReviewPanel.add(new JLabel("Rating out of 10:"));
        inputReviewPanel.add(ratingSlider);
        inputReviewPanel.add(new JLabel("Comments:"));
        inputReviewPanel.add(commentsText);
    }

    // MODIFIES: this
    // EFFECTS: processes and handles JSlider events for rating slider
    @Override
    public void stateChanged(ChangeEvent e) {
        JSlider source = (JSlider) e.getSource();
        if (!source.getValueIsAdjusting()) {
            ratingInput = (int) source.getValue();
        }
    }

    // MODIFIES: this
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

    // MODIFIES: this
    // EFFECTS: displays and processes operation for adding a review to a restaurant
    public void addReview() {
        int input = JOptionPane.showConfirmDialog(this, inputReviewPanel,
                "Please Enter Restaurant Details", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            restaurant.addReview(ratingInput, commentsText.getText());
            dispose();
            new RestaurantFrameGUI(restaurant);
        }
    }

    // MODIFIES: this
    // EFFECTS: displays and processes operation for changing an existing review
    private void changeReview() {
        updateInputReviewPanel();
        int input = JOptionPane.showConfirmDialog(this, inputReviewPanel,
                "Please Enter Restaurant Details", JOptionPane.OK_CANCEL_OPTION);
        if (input == JOptionPane.OK_OPTION) {
            restaurant.addReview(ratingInput, commentsText.getText());
            dispose();
            new RestaurantFrameGUI(restaurant);
        }
    }

    // MODIFIES: this
    // EFFECTS: changes default review panel to display existing values for review
    private void updateInputReviewPanel() {
        ratingSlider.setValue(review.getRating());
        commentsText.setText(review.getComments());
    }
}
