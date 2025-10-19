package com.ecommerce.ui;

import com.ecommerce.models.User;
import com.ecommerce.ui.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Order Confirmation screen for CoinCart
 */
public class OrderConfirmation extends JFrame {
    private User currentUser;
    private JLabel successMessageLabel;
    private JButton continueShoppingButton;
    private JButton playGamesButton;
    
    public OrderConfirmation(User user) {
        this.currentUser = user;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Order Confirmation - CoinCart");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UIConstants.BACKGROUND_GRAY);
    }
    
    private void initializeComponents() {
        // Success message
        successMessageLabel = new JLabel("<html><center>Order Placed Successfully!<br>Thank you for shopping with CoinCart.</center></html>", JLabel.CENTER);
        UIConstants.applyHeadingStyle(successMessageLabel);
        successMessageLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        successMessageLabel.setForeground(UIConstants.SUCCESS_GREEN);
        
        // Continue Shopping button
        continueShoppingButton = new JButton("Continue Shopping");
        UIConstants.applyPrimaryButtonStyle(continueShoppingButton);
        continueShoppingButton.setPreferredSize(new Dimension(200, UIConstants.BUTTON_HEIGHT));
        continueShoppingButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        // Play Games button
        playGamesButton = new JButton("Play Games Earn Coins");
        UIConstants.applySuccessButtonStyle(playGamesButton);
        playGamesButton.setPreferredSize(new Dimension(200, UIConstants.BUTTON_HEIGHT));
        playGamesButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        // Success icon
        JLabel successIcon = new JLabel("✓", JLabel.CENTER);
        successIcon.setFont(new Font("Segoe UI", Font.BOLD, 72));
        successIcon.setForeground(UIConstants.SUCCESS_GREEN);
        successIcon.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Message panel
        JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        messagePanel.setBackground(UIConstants.BACKGROUND_GRAY);
        messagePanel.add(successMessageLabel);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonsPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        buttonsPanel.add(continueShoppingButton);
        buttonsPanel.add(playGamesButton);
        
        // Add components to content panel
        contentPanel.add(successIcon);
        contentPanel.add(messagePanel);
        contentPanel.add(buttonsPanel);
        
        // Center the content
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(contentPanel, gbc);
        
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        continueShoppingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open the dashboard
                SwingUtilities.invokeLater(() -> {
                    new MainFrame(currentUser).setVisible(true);
                    dispose();
                });
            }
        });
        
        playGamesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open the quiz game
                SwingUtilities.invokeLater(() -> {
                    new QuizGameFrame(currentUser).setVisible(true);
                    dispose();
                });
            }
        });
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            // Create a dummy user for testing
            User dummyUser = new User();
            dummyUser.setName("Test User");
            new OrderConfirmation(dummyUser).setVisible(true);
        });
    }
}
