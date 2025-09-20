package com.cashcollector.entities;

import java.awt.Rectangle;

/**
 * Player entity representing the main character that the user controls.
 * The player can move around, collect cash, and interact with other entities.
 */
public class Player {
    private int x, y;           // Position coordinates
    private int hunger;         // Hunger level (0-100)
    private int cashCarried;    // Amount of cash currently carried
    private int size;           // Size for collision detection
    private int speed;          // Movement speed
    
    // Constants
    public static final int MAX_HUNGER = 100;
    public static final int DEFAULT_SIZE = 30;
    public static final int DEFAULT_SPEED = 5;
    
    /**
     * Creates a new Player at the specified position
     */
    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.hunger = MAX_HUNGER;
        this.cashCarried = 0;
        this.size = DEFAULT_SIZE;
        this.speed = DEFAULT_SPEED;
    }
    
    /**
     * Moves the player by the specified offsets, ensuring they stay within bounds
     */
    public void move(int dx, int dy, int worldWidth, int worldHeight) {
        // Calculate new position
        int newX = x + dx * speed;
        int newY = y + dy * speed;
        
        // Keep player within world bounds
        if (newX >= 0 && newX <= worldWidth - size) {
            x = newX;
        }
        if (newY >= 0 && newY <= worldHeight - size) {
            y = newY;
        }
    }
    
    /**
     * Collects cash and adds it to inventory
     */
    public void collectCash(int amount) {
        cashCarried += amount;
    }
    
    /**
     * Deposits all carried cash and returns the amount deposited
     */
    public int depositCash() {
        int amount = cashCarried;
        cashCarried = 0;
        return amount;
    }
    
    /**
     * Removes cash from player (used when enemies steal cash)
     * Returns the actual amount stolen
     */
    public int loseCash(int amount) {
        int actualLoss = Math.min(amount, cashCarried);
        cashCarried -= actualLoss;
        return actualLoss;
    }
    
    /**
     * Consumes food to restore hunger
     */
    public void eat(int hungerRestored) {
        hunger = Math.min(MAX_HUNGER, hunger + hungerRestored);
    }
    
    /**
     * Decreases hunger by specified amount
     */
    public void decreaseHunger(int amount) {
        hunger = Math.max(0, hunger - amount);
    }
    
    /**
     * Returns collision rectangle for this player
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
    
    /**
     * Checks if player is alive (hunger > 0)
     */
    public boolean isAlive() {
        return hunger > 0;
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getHunger() { return hunger; }
    public int getCashCarried() { return cashCarried; }
    public int getSize() { return size; }
    public int getSpeed() { return speed; }
    
    // Setters (if needed for special cases)
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setHunger(int hunger) {
        this.hunger = Math.max(0, Math.min(MAX_HUNGER, hunger));
    }
}