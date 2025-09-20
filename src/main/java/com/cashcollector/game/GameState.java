package com.cashcollector.game;

import com.cashcollector.entities.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Manages the overall game state including all entities and game progression.
 */
public class GameState {
    // Game world dimensions
    public static final int WORLD_WIDTH = 800;
    public static final int WORLD_HEIGHT = 600;
    
    // Game timing
    public static final long HUNGER_DECAY_INTERVAL = 3000; // 3 seconds in milliseconds
    public static final int HUNGER_DECAY_AMOUNT = 1;
    
    // Entity lists
    private Player player;
    private Bank bank;
    private List<Food> foodShops;
    private List<Cash> cashItems;
    private List<Enemy> enemies;
    
    // Game state
    private boolean gameOver;
    private long gameStartTime;
    private long lastHungerDecay;
    private int highScore;
    private Random random;
    
    // Notification system
    private String lastNotification;
    private long notificationTime;
    private static final long NOTIFICATION_DURATION = 2000; // 2 seconds
    
    /**
     * Initializes a new game state
     */
    public GameState() {
        this.random = new Random();
        this.gameOver = false;
        this.gameStartTime = System.currentTimeMillis();
        this.lastHungerDecay = gameStartTime;
        this.highScore = 0;
        this.lastNotification = "";
        this.notificationTime = 0;
        
        initializeEntities();
    }
    
    /**
     * Initializes all game entities in their starting positions
     */
    private void initializeEntities() {
        // Create player at center-left of screen
        player = new Player(50, WORLD_HEIGHT / 2);
        
        // Create bank in top-right corner
        bank = new Bank(WORLD_WIDTH - 100, 50);
        
        // Create food shops
        foodShops = new ArrayList<>();
        foodShops.add(Food.createBread(WORLD_WIDTH - 100, WORLD_HEIGHT - 100));
        foodShops.add(Food.createApple(100, WORLD_HEIGHT - 100));
        foodShops.add(Food.createMeal(WORLD_WIDTH / 2, WORLD_HEIGHT - 100));
        
        // Create initial cash items scattered around
        cashItems = new ArrayList<>();
        spawnInitialCash();
        
        // Create enemies
        enemies = new ArrayList<>();
        spawnInitialEnemies();
    }
    
    /**
     * Spawns initial cash items around the world
     */
    private void spawnInitialCash() {
        for (int i = 0; i < 15; i++) {
            int x = random.nextInt(WORLD_WIDTH - 50) + 25;
            int y = random.nextInt(WORLD_HEIGHT - 50) + 25;
            int value = 5 + random.nextInt(16); // 5-20 value
            cashItems.add(new Cash(x, y, value));
        }
    }
    
    /**
     * Spawns initial enemies
     */
    private void spawnInitialEnemies() {
        for (int i = 0; i < 3; i++) {
            int x = random.nextInt(WORLD_WIDTH - 100) + 50;
            int y = random.nextInt(WORLD_HEIGHT - 100) + 50;
            enemies.add(new Enemy(x, y));
        }
    }
    
    /**
     * Spawns a new cash item at a random location
     */
    public void spawnCash() {
        int x = random.nextInt(WORLD_WIDTH - 50) + 25;
        int y = random.nextInt(WORLD_HEIGHT - 50) + 25;
        int value = 5 + random.nextInt(16);
        cashItems.add(new Cash(x, y, value));
    }
    
    /**
     * Updates the game state for one frame
     */
    public void update(boolean[] keyStates, boolean interactPressed, boolean purchasePressed) {
        if (gameOver) return;
        
        // Handle player movement
        GameMechanics.handlePlayerMovement(player, keyStates, WORLD_WIDTH, WORLD_HEIGHT);
        
        // Handle cash collection
        GameMechanics.handleCashCollection(player, cashItems);
        
        // Handle bank interaction
        boolean bankInteractionSuccess = GameMechanics.handleBankInteraction(player, bank, interactPressed);
        if (bankInteractionSuccess) {
            showNotification("Deposited $" + bank.getBalance() + " to bank!");
            System.out.println("Bank deposit successful! New balance: $" + bank.getBalance());
        }
        
        // Handle food purchases
        for (Food food : foodShops) {
            boolean purchaseSuccess = GameMechanics.handleFoodPurchase(player, food, bank, purchasePressed);
            if (purchaseSuccess) {
                showNotification("Bought " + food.getName() + " for $" + food.getCost() + "!");
                System.out.println("Purchased " + food.getName() + " for $" + food.getCost() + ". Hunger restored!");
                break; // Only allow one purchase per frame
            }
        }
        
        // Update enemies
        GameMechanics.updateEnemies(enemies, WORLD_WIDTH, WORLD_HEIGHT);
        
        // Handle enemy interactions
        GameMechanics.handleEnemyInteractions(player, enemies);
        
        // Process hunger decay
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastHungerDecay >= HUNGER_DECAY_INTERVAL) {
            player.decreaseHunger(HUNGER_DECAY_AMOUNT);
            lastHungerDecay = currentTime;
        }
        
        // Spawn new cash occasionally
        if (cashItems.size() < 10 && random.nextInt(120) == 0) { // ~2% chance per frame
            spawnCash();
        }
        
        // Check game over condition
        if (GameMechanics.isGameOver(player)) {
            gameOver = true;
            updateHighScore();
        }
    }
    
    /**
     * Updates high score if current survival time is better
     */
    private void updateHighScore() {
        int currentScore = getSurvivalTime();
        if (currentScore > highScore) {
            highScore = currentScore;
        }
    }
    
    /**
     * Resets the game to initial state
     */
    public void resetGame() {
        gameOver = false;
        gameStartTime = System.currentTimeMillis();
        lastHungerDecay = gameStartTime;
        
        // Clear existing entities
        cashItems.clear();
        enemies.clear();
        foodShops.clear();
        
        // Reinitialize entities
        initializeEntities();
    }
    
    /**
     * Calculates survival time in seconds
     */
    public int getSurvivalTime() {
        long endTime = gameOver ? System.currentTimeMillis() : System.currentTimeMillis();
        return (int) ((endTime - gameStartTime) / 1000);
    }
    
    /**
     * Shows a notification message
     */
    public void showNotification(String message) {
        lastNotification = message;
        notificationTime = System.currentTimeMillis();
    }
    
    /**
     * Gets the current notification if still active
     */
    public String getCurrentNotification() {
        if (System.currentTimeMillis() - notificationTime < NOTIFICATION_DURATION) {
            return lastNotification;
        }
        return null;
    }
    
    // Getters
    public Player getPlayer() { return player; }
    public Bank getBank() { return bank; }
    public List<Food> getFoodShops() { return foodShops; }
    public List<Cash> getCashItems() { return cashItems; }
    public List<Enemy> getEnemies() { return enemies; }
    public boolean isGameOver() { return gameOver; }
    public int getHighScore() { return highScore; }
    public long getGameStartTime() { return gameStartTime; }
}