package com.cashcollector;

import com.cashcollector.ui.GameWindow;

import javax.swing.*;

/**
 * Main application entry point for the Cash Collector Survival Game.
 */
public class Main {
    
    /**
     * Main method - starts the Cash Collector game
     */
    public static void main(String[] args) {
        // Set system look and feel for better native appearance
        try {
            // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            // If system look and feel is not available, use default
            System.out.println("Could not set system look and feel, using default.");
        }
        
        // Ensure GUI updates happen on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Create and show the game window
                GameWindow gameWindow = new GameWindow();
                gameWindow.showGame();
                
            } catch (Exception e) {
                // Handle any unexpected errors during startup
                System.err.println("Error starting Cash Collector game:");
                e.printStackTrace();
                
                // Show error dialog to user
                JOptionPane.showMessageDialog(
                    null,
                    "An error occurred while starting the game:\n" + e.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE
                );
                
                System.exit(1);
            }
        });
    }
}