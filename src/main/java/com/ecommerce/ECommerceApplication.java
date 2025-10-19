package com.ecommerce;

import com.ecommerce.ui.LoginFrame;

import javax.swing.*;

/**
 * Main application launcher for CoinCart - Shop, Play, Save with Coins!
 */
public class ECommerceApplication {
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Error setting look and feel: " + e.getMessage());
        }
        
        // Skip database connection for demo
        System.out.println("Running CoinCart in demo mode (no database required)");
        
        // Start the application
        SwingUtilities.invokeLater(() -> {
            try {
                new LoginFrame().setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                    "Error starting application: " + e.getMessage(), 
                    "Application Error", 
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}
