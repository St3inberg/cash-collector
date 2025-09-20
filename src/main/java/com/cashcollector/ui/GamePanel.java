package com.cashcollector.ui;

import com.cashcollector.game.Game;
import com.cashcollector.game.GameState;
import com.cashcollector.entities.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;

/**
 * Main game panel that handles rendering the game world and UI elements.
 */
public class GamePanel extends JPanel implements KeyListener {
    
    private Game game;
    private final int PANEL_WIDTH = 800;
    private final int PANEL_HEIGHT = 600;
    
    // Colors
    private static final Color BACKGROUND_COLOR = new Color(34, 139, 34); // Forest Green
    private static final Color PLAYER_COLOR = Color.BLUE;
    private static final Color CASH_COLOR = Color.GREEN;
    private static final Color BANK_COLOR = Color.GRAY;
    private static final Color FOOD_COLOR = Color.RED;
    private static final Color ENEMY_COLOR = Color.ORANGE;
    private static final Color UI_BACKGROUND = new Color(0, 0, 0, 128); // Semi-transparent black
    private static final Color UI_TEXT = Color.WHITE;
    private static final Color HUNGER_BAR_FULL = Color.GREEN;
    private static final Color HUNGER_BAR_MEDIUM = Color.YELLOW;
    private static final Color HUNGER_BAR_LOW = Color.RED;
    
    // UI positioning
    private static final int UI_MARGIN = 10;
    private static final int HUNGER_BAR_WIDTH = 200;
    private static final int HUNGER_BAR_HEIGHT = 20;
    
    /**
     * Creates a new GamePanel
     */
    public GamePanel(Game game) {
        this.game = game;
        
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setFocusable(true);
        addKeyListener(this);
        setBackground(BACKGROUND_COLOR);
    }
    
    /**
     * Paints the game world and UI
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        GameState gameState = game.getGameState();
        
        // Draw game entities
        drawCash(g2d, gameState.getCashItems());
        drawBank(g2d, gameState.getBank());
        drawFoodShops(g2d, gameState.getFoodShops());
        drawEnemies(g2d, gameState.getEnemies());
        drawPlayer(g2d, gameState.getPlayer());
        
        // Draw UI elements
        drawHUD(g2d, gameState);
        
        // Draw interaction hints
        drawInteractionHints(g2d, gameState);
        
        // Draw notifications
        drawNotifications(g2d, gameState);
        
        // Draw game over screen if needed
        if (gameState.isGameOver()) {
            drawGameOverScreen(g2d, gameState);
        }
        
        // Draw pause screen if needed
        if (game.isPaused()) {
            drawPauseScreen(g2d);
        }
    }
    
    /**
     * Draws all cash items
     */
    private void drawCash(Graphics2D g2d, List<Cash> cashItems) {
        g2d.setColor(CASH_COLOR);
        for (Cash cash : cashItems) {
            if (!cash.isCollected()) {
                g2d.fillRect(cash.getX(), cash.getY(), cash.getSize(), cash.getSize());
                
                // Draw cash value
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.BOLD, 10));
                g2d.drawString("$" + cash.getValue(), cash.getX() + 2, cash.getY() + 12);
                g2d.setColor(CASH_COLOR);
            }
        }
    }
    
    /**
     * Draws the bank
     */
    private void drawBank(Graphics2D g2d, Bank bank) {
        Player player = game.getGameState().getPlayer();
        
        // Draw interaction zone if player is nearby
        if (bank.canInteract(player)) {
            g2d.setColor(new Color(255, 255, 0, 50)); // Semi-transparent yellow
            Rectangle interactionBounds = bank.getInteractionBounds();
            g2d.fillRect(interactionBounds.x, interactionBounds.y, 
                        interactionBounds.width, interactionBounds.height);
        }
        
        g2d.setColor(BANK_COLOR);
        g2d.fillRect(bank.getX(), bank.getY(), bank.getSize(), bank.getSize());
        
        // Draw bank border
        g2d.setColor(Color.BLACK);
        g2d.drawRect(bank.getX(), bank.getY(), bank.getSize(), bank.getSize());
        
        // Draw bank label
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("BANK", bank.getX() + 8, bank.getY() + 25);
        g2d.drawString("$" + bank.getBalance(), bank.getX() + 5, bank.getY() + 40);
    }
    
    /**
     * Draws all food shops
     */
    private void drawFoodShops(Graphics2D g2d, List<Food> foodShops) {
        Player player = game.getGameState().getPlayer();
        
        for (Food food : foodShops) {
            // Draw interaction zone if player is nearby
            if (food.canInteract(player)) {
                g2d.setColor(new Color(255, 0, 255, 50)); // Semi-transparent magenta
                Rectangle interactionBounds = food.getInteractionBounds();
                g2d.fillRect(interactionBounds.x, interactionBounds.y, 
                            interactionBounds.width, interactionBounds.height);
            }
            
            g2d.setColor(FOOD_COLOR);
            g2d.fillRect(food.getX(), food.getY(), food.getSize(), food.getSize());
            
            // Draw food border
            g2d.setColor(Color.BLACK);
            g2d.drawRect(food.getX(), food.getY(), food.getSize(), food.getSize());
            
            // Draw food info
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 10));
            g2d.drawString(food.getName(), food.getX() + 2, food.getY() + 12);
            g2d.drawString("$" + food.getCost(), food.getX() + 2, food.getY() + 25);
        }
    }
    
    /**
     * Draws all enemies
     */
    private void drawEnemies(Graphics2D g2d, List<Enemy> enemies) {
        g2d.setColor(ENEMY_COLOR);
        for (Enemy enemy : enemies) {
            g2d.fillOval(enemy.getX(), enemy.getY(), enemy.getSize(), enemy.getSize());
            
            // Draw enemy border
            g2d.setColor(Color.BLACK);
            g2d.drawOval(enemy.getX(), enemy.getY(), enemy.getSize(), enemy.getSize());
        }
    }
    
    /**
     * Draws the player
     */
    private void drawPlayer(Graphics2D g2d, Player player) {
        g2d.setColor(PLAYER_COLOR);
        g2d.fillRect(player.getX(), player.getY(), player.getSize(), player.getSize());
        
        // Draw player border
        g2d.setColor(Color.BLACK);
        g2d.drawRect(player.getX(), player.getY(), player.getSize(), player.getSize());
    }
    
    /**
     * Draws the heads-up display (HUD)
     */
    private void drawHUD(Graphics2D g2d, GameState gameState) {
        Player player = gameState.getPlayer();
        
        // Draw HUD background
        g2d.setColor(UI_BACKGROUND);
        g2d.fillRect(0, 0, getWidth(), 60);
        
        // Draw hunger bar
        drawHungerBar(g2d, player.getHunger(), UI_MARGIN, UI_MARGIN);
        
        // Draw cash carried
        g2d.setColor(UI_TEXT);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Cash Carried: $" + player.getCashCarried(), UI_MARGIN, 45);
        
        // Draw bank balance
        g2d.drawString("Bank Balance: $" + gameState.getBank().getBalance(), 
                      UI_MARGIN + 150, 45);
        
        // Draw survival time
        g2d.drawString("Time: " + gameState.getSurvivalTime() + "s", 
                      UI_MARGIN + 320, 45);
        
        // Draw high score
        g2d.drawString("High Score: " + gameState.getHighScore() + "s", 
                      UI_MARGIN + 450, 45);
        
        // Draw FPS (for debugging)
        if (game.getCurrentFps() > 0) {
            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            g2d.drawString("FPS: " + game.getCurrentFps(), getWidth() - 60, 15);
        }
    }
    
    /**
     * Draws the hunger bar
     */
    private void drawHungerBar(Graphics2D g2d, int hunger, int x, int y) {
        // Draw hunger bar background
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y, HUNGER_BAR_WIDTH, HUNGER_BAR_HEIGHT);
        
        // Calculate hunger bar fill
        int fillWidth = (int) ((hunger / 100.0) * HUNGER_BAR_WIDTH);
        
        // Choose color based on hunger level
        Color hungerColor;
        if (hunger > 60) {
            hungerColor = HUNGER_BAR_FULL;
        } else if (hunger > 30) {
            hungerColor = HUNGER_BAR_MEDIUM;
        } else {
            hungerColor = HUNGER_BAR_LOW;
        }
        
        // Draw hunger bar fill
        g2d.setColor(hungerColor);
        g2d.fillRect(x, y, fillWidth, HUNGER_BAR_HEIGHT);
        
        // Draw hunger bar border
        g2d.setColor(Color.WHITE);
        g2d.drawRect(x, y, HUNGER_BAR_WIDTH, HUNGER_BAR_HEIGHT);
        
        // Draw hunger text
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("Hunger: " + hunger + "%", x + 5, y + 15);
    }
    
    /**
     * Draws interaction hints based on player position
     */
    private void drawInteractionHints(Graphics2D g2d, GameState gameState) {
        Player player = gameState.getPlayer();
        Bank bank = gameState.getBank();
        List<Food> foodShops = gameState.getFoodShops();
        
        // Check if player can interact with bank
        if (com.cashcollector.game.GameMechanics.canInteractWithBank(player, bank)) {
            drawHint(g2d, "Press E to deposit $" + player.getCashCarried(), 
                    bank.getX() + bank.getSize()/2, bank.getY() - 10);
        } else if (bank.canInteract(player) && player.getCashCarried() == 0) {
            drawHint(g2d, "Collect cash first!", 
                    bank.getX() + bank.getSize()/2, bank.getY() - 10);
        }
        
        // Check if player can interact with food shops
        Food nearFood = com.cashcollector.game.GameMechanics.getNearestInteractableFood(player, foodShops, bank);
        if (nearFood != null) {
            if (com.cashcollector.game.GameMechanics.canPurchaseFood(player, nearFood, bank)) {
                drawHint(g2d, "Press F to buy " + nearFood.getName() + " ($" + nearFood.getCost() + ")", 
                        nearFood.getX() + nearFood.getSize()/2, nearFood.getY() - 10);
            } else {
                drawHint(g2d, "Need $" + nearFood.getCost() + " in bank", 
                        nearFood.getX() + nearFood.getSize()/2, nearFood.getY() - 10);
            }
        }
        
        // Draw general game hints at bottom of screen
        drawGeneralHints(g2d);
    }
    
    /**
     * Draws a hint message at the specified location
     */
    private void drawHint(Graphics2D g2d, String message, int x, int y) {
        // Calculate text bounds for background
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(message);
        int textHeight = fm.getHeight();
        
        // Draw semi-transparent background
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRoundRect(x - textWidth/2 - 5, y - textHeight, textWidth + 10, textHeight + 5, 5, 5);
        
        // Draw text
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString(message, x - textWidth/2, y - 3);
    }
    
    /**
     * Draws general game hints at the bottom of the screen
     */
    private void drawGeneralHints(Graphics2D g2d) {
        String[] hints = {
            "WASD/Arrows: Move  |  E: Bank  |  F: Food  |  Space: Pause",
            "Collect green cash → Deposit at bank → Buy food to survive!"
        };
        
        g2d.setColor(new Color(0, 0, 0, 128));
        g2d.fillRect(0, getHeight() - 50, getWidth(), 50);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        
        for (int i = 0; i < hints.length; i++) {
            FontMetrics fm = g2d.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(hints[i])) / 2;
            int y = getHeight() - 35 + (i * 15);
            g2d.drawString(hints[i], x, y);
        }
    }
    
    /**
     * Draws current notifications
     */
    private void drawNotifications(Graphics2D g2d, GameState gameState) {
        String notification = gameState.getCurrentNotification();
        if (notification != null) {
            // Calculate position (center top of screen)
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(notification);
            int x = (getWidth() - textWidth) / 2;
            int y = 100;
            
            // Draw background
            g2d.setColor(new Color(0, 255, 0, 200)); // Green background
            g2d.fillRoundRect(x - 10, y - 20, textWidth + 20, 30, 10, 10);
            
            // Draw border
            g2d.setColor(Color.BLACK);
            g2d.drawRoundRect(x - 10, y - 20, textWidth + 20, 30, 10, 10);
            
            // Draw text
            g2d.setColor(Color.BLACK);
            g2d.drawString(notification, x, y);
        }
    }
    
    /**
     * Draws the game over screen
     */
    private void drawGameOverScreen(Graphics2D g2d, GameState gameState) {
        // Draw semi-transparent overlay
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        // Draw game over text
        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Arial", Font.BOLD, 48));
        FontMetrics fm = g2d.getFontMetrics();
        String gameOverText = "GAME OVER";
        int x = (getWidth() - fm.stringWidth(gameOverText)) / 2;
        g2d.drawString(gameOverText, x, getHeight() / 2 - 50);
        
        // Draw survival time
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        fm = g2d.getFontMetrics();
        String survivalText = "Survived: " + gameState.getSurvivalTime() + " seconds";
        x = (getWidth() - fm.stringWidth(survivalText)) / 2;
        g2d.drawString(survivalText, x, getHeight() / 2);
        
        // Draw high score
        String highScoreText = "High Score: " + gameState.getHighScore() + " seconds";
        x = (getWidth() - fm.stringWidth(highScoreText)) / 2;
        g2d.drawString(highScoreText, x, getHeight() / 2 + 30);
        
        // Draw restart instruction
        g2d.setFont(new Font("Arial", Font.PLAIN, 18));
        fm = g2d.getFontMetrics();
        String restartText = "Press R to restart";
        x = (getWidth() - fm.stringWidth(restartText)) / 2;
        g2d.drawString(restartText, x, getHeight() / 2 + 80);
    }
    
    /**
     * Draws the pause screen
     */
    private void drawPauseScreen(Graphics2D g2d) {
        // Draw semi-transparent overlay
        g2d.setColor(new Color(0, 0, 0, 128));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        // Draw pause text
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 36));
        FontMetrics fm = g2d.getFontMetrics();
        String pauseText = "PAUSED";
        int x = (getWidth() - fm.stringWidth(pauseText)) / 2;
        g2d.drawString(pauseText, x, getHeight() / 2);
        
        // Draw unpause instruction
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 18));
        fm = g2d.getFontMetrics();
        String unpauseText = "Press SPACE to continue";
        x = (getWidth() - fm.stringWidth(unpauseText)) / 2;
        g2d.drawString(unpauseText, x, getHeight() / 2 + 40);
    }
    
    // KeyListener implementation
    @Override
    public void keyPressed(KeyEvent e) {
        game.handleKeyPress(e.getKeyCode());
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        game.handleKeyRelease(e.getKeyCode());
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
}