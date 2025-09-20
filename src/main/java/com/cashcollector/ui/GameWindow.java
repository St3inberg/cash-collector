package com.cashcollector.ui;

import com.cashcollector.game.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Main game window that contains the game panel and handles window events.
 */
public class GameWindow extends JFrame {
    
    private Game game;
    private GamePanel gamePanel;
    private Timer repaintTimer;
    
    private static final String GAME_TITLE = "Cash Collector - Survival Game";
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 640; // Extra space for window decorations
    
    /**
     * Creates a new GameWindow
     */
    public GameWindow() {
        initializeGame();
        initializeUI();
        setupWindowEvents();
        startRepaintTimer();
    }
    
    /**
     * Initializes the game engine
     */
    private void initializeGame() {
        game = new Game();
    }
    
    /**
     * Initializes the user interface
     */
    private void initializeUI() {
        setTitle(GAME_TITLE);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        
        // Create game panel
        gamePanel = new GamePanel(game);
        add(gamePanel, BorderLayout.CENTER);
        
        // Create menu bar
        createMenuBar();
        
        // Set window size and center on screen
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        
        // Set window icon (if available)
        try {
            // You can add an icon here if you have one
            // setIconImage(ImageIO.read(getClass().getResource("/icon.png")));
        } catch (Exception e) {
            // Icon not found, continue without it
        }
    }
    
    /**
     * Creates the menu bar with game controls
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // Game menu
        JMenu gameMenu = new JMenu("Game");
        
        JMenuItem startItem = new JMenuItem("Start");
        startItem.addActionListener(e -> startGame());
        startItem.setAccelerator(KeyStroke.getKeyStroke("F1"));
        
        JMenuItem pauseItem = new JMenuItem("Pause/Resume");
        pauseItem.addActionListener(e -> togglePause());
        pauseItem.setAccelerator(KeyStroke.getKeyStroke("SPACE"));
        
        JMenuItem restartItem = new JMenuItem("Restart");
        restartItem.addActionListener(e -> restartGame());
        restartItem.setAccelerator(KeyStroke.getKeyStroke("F2"));
        
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> exitGame());
        exitItem.setAccelerator(KeyStroke.getKeyStroke("alt F4"));
        
        gameMenu.add(startItem);
        gameMenu.add(pauseItem);
        gameMenu.addSeparator();
        gameMenu.add(restartItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        
        JMenuItem controlsItem = new JMenuItem("Controls");
        controlsItem.addActionListener(e -> showControls());
        
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        
        helpMenu.add(controlsItem);
        helpMenu.add(aboutItem);
        
        menuBar.add(gameMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Sets up window event handlers
     */
    private void setupWindowEvents() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitGame();
            }
            
            @Override
            public void windowActivated(WindowEvent e) {
                // Ensure game panel has focus for key input
                gamePanel.requestFocusInWindow();
            }
        });
    }
    
    /**
     * Starts the repaint timer for smooth graphics
     */
    private void startRepaintTimer() {
        repaintTimer = new Timer(16, e -> gamePanel.repaint()); // ~60 FPS
        repaintTimer.start();
    }
    
    /**
     * Starts the game
     */
    public void startGame() {
        game.start();
        gamePanel.requestFocusInWindow();
    }
    
    /**
     * Toggles game pause
     */
    public void togglePause() {
        game.togglePause();
        gamePanel.requestFocusInWindow();
    }
    
    /**
     * Restarts the game
     */
    public void restartGame() {
        game.resetGame();
        if (!game.isRunning()) {
            game.start();
        }
        gamePanel.requestFocusInWindow();
    }
    
    /**
     * Shows the controls dialog
     */
    private void showControls() {
        String controlsText = 
            "GAME CONTROLS:\n\n" +
            "Movement:\n" +
            "  WASD or Arrow Keys - Move player\n\n" +
            "Actions:\n" +
            "  E - Deposit cash at bank\n" +
            "  F - Buy food at shop\n\n" +
            "Game:\n" +
            "  SPACE - Pause/Resume\n" +
            "  R - Restart (when game over)\n" +
            "  ESC - Exit game\n\n" +
            "OBJECTIVE:\n" +
            "Collect green cash squares, deposit them at the bank,\n" +
            "and buy food to keep your hunger above zero!\n" +
            "Avoid orange enemies that steal your cash!";
        
        JOptionPane.showMessageDialog(this, controlsText, "Game Controls", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Shows the about dialog
     */
    private void showAbout() {
        String aboutText = 
            "Cash Collector - Survival Game\n\n" +
            "A simple Java desktop survival game where you collect cash,\n" +
            "manage your hunger, and try to survive as long as possible.\n\n" +
            "Features:\n" +
            "• Cash collection and banking system\n" +
            "• Hunger management with food purchases\n" +
            "• Enemy interactions\n" +
            "• High score tracking\n\n" +
            "Built with Java Swing\n" +
            "Version 1.0";
        
        JOptionPane.showMessageDialog(this, aboutText, "About Cash Collector", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Exits the game after confirmation
     */
    private void exitGame() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit the game?",
            "Exit Game",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            // Stop game and timers
            game.stop();
            if (repaintTimer != null) {
                repaintTimer.stop();
            }
            
            // Exit application
            System.exit(0);
        }
    }
    
    /**
     * Makes the window visible and starts the game
     */
    public void showGame() {
        setVisible(true);
        gamePanel.requestFocusInWindow();
        
        // Show welcome message
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                this,
                "Welcome to Cash Collector!\n\n" +
                "Collect cash, deposit it at the bank, and buy food to survive.\n" +
                "Press F1 to start or use the Game menu.\n" +
                "Press F1 to see controls.",
                "Welcome!",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
    }
    
    /**
     * Gets the game instance
     */
    public Game getGame() {
        return game;
    }
    
    /**
     * Gets the game panel
     */
    public GamePanel getGamePanel() {
        return gamePanel;
    }
}