package gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class HomePageGUI extends JFrame implements ActionListener {

    JFrame mainFrame;
    JButton loadButton;
    JButton newButton;
    JLabel greetingMsg;
    JPanel panel;

    public HomePageGUI() {
        mainFrame = new JFrame("Main Menu");
        greetingMsg = new JLabel("Welcome to the Restaurant Review Manager!");

        loadButton = new JButton("Load File");
        newButton = new JButton("New File");
        loadButton.addActionListener(null); // learn how action listener works
        newButton.addActionListener(this);

        panel = new JPanel();
        //panel.setBackground(Color.PINK);
        panel.setBorder(BorderFactory.createEmptyBorder(200, 200, 200, 200));
        panel.setLayout(new GridLayout(3, 1));
        panel.add(greetingMsg);
        panel.add(loadButton);
        panel.add(newButton);

        mainFrame.add(panel, BorderLayout.CENTER);
        mainFrame.setDefaultCloseOperation(EXIT_ON_CLOSE); // pop up window w/ option to save to file
        mainFrame.pack();
        mainFrame.setVisible(true);
        mainFrame.setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        mainFrame = new ManagerGUI();
    }
}
