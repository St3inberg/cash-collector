package com.cashcollector.entities;

import java.awt.Rectangle;

/**
 * Bank entity where players can deposit their carried cash.
 * The bank stores the player's balance safely.
 */
public class Bank {
    private int x, y;           // Position coordinates
    private int balance;        // Current balance stored in bank
    private int size;           // Size for collision detection
    private int interactionRange; // Range within which player can interact
    
    // Constants
    public static final int DEFAULT_SIZE = 50;
    public static final int DEFAULT_INTERACTION_RANGE = 60;
    
    /**
     * Creates a new Bank at the specified position
     */
    public Bank(int x, int y) {
        this.x = x;
        this.y = y;
        this.balance = 0;
        this.size = DEFAULT_SIZE;
        this.interactionRange = DEFAULT_INTERACTION_RANGE;
    }
    
    /**
     * Deposits cash into the bank and returns true if successful
     */
    public boolean deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
    
    /**
     * Withdraws cash from bank if sufficient balance exists
     */
    public boolean withdraw(int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if player is close enough to interact with bank
     */
    public boolean canInteract(Player player) {
        Rectangle playerBounds = player.getBounds();
        Rectangle interactionArea = new Rectangle(
            x - interactionRange/2, 
            y - interactionRange/2, 
            size + interactionRange, 
            size + interactionRange
        );
        return interactionArea.intersects(playerBounds);
    }
    
    /**
     * Returns collision rectangle for this bank
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
    
    /**
     * Returns the interaction area rectangle
     */
    public Rectangle getInteractionBounds() {
        return new Rectangle(
            x - interactionRange/2, 
            y - interactionRange/2, 
            size + interactionRange, 
            size + interactionRange
        );
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getBalance() { return balance; }
    public int getSize() { return size; }
    public int getInteractionRange() { return interactionRange; }
    
    // Setters
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setBalance(int balance) {
        this.balance = Math.max(0, balance);
    }
}