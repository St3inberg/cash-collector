package com.cashcollector.entities;

import java.awt.Rectangle;

/**
 * Food entity representing a food shop where players can buy food to restore hunger.
 * Different food types have different costs and hunger restoration values.
 */
public class Food {
    private int x, y;           // Position coordinates
    private int cost;           // Cost to purchase this food
    private int hungerRestored; // Amount of hunger restored when consumed
    private int size;           // Size for collision detection
    private int interactionRange; // Range within which player can interact
    private String name;        // Name of the food type
    
    // Constants
    public static final int DEFAULT_SIZE = 40;
    public static final int DEFAULT_INTERACTION_RANGE = 50;
    
    // Food types
    public static final String BREAD = "Bread";
    public static final String APPLE = "Apple";
    public static final String MEAL = "Meal";
    
    /**
     * Creates a new Food shop at the specified position
     */
    public Food(int x, int y, String name, int cost, int hungerRestored) {
        this.x = x;
        this.y = y;
        this.name = name;
        this.cost = cost;
        this.hungerRestored = hungerRestored;
        this.size = DEFAULT_SIZE;
        this.interactionRange = DEFAULT_INTERACTION_RANGE;
    }
    
    /**
     * Creates a basic food shop with default bread
     */
    public Food(int x, int y) {
        this(x, y, BREAD, 20, 30);
    }
    
    /**
     * Attempts to purchase food with the given bank balance
     * Returns true if purchase successful, false if insufficient funds
     */
    public boolean purchase(Bank bank) {
        if (bank.getBalance() >= cost) {
            return bank.withdraw(cost);
        }
        return false;
    }
    
    /**
     * Checks if player is close enough to interact with food shop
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
     * Returns collision rectangle for this food shop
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
    
    /**
     * Creates different food types with predefined values
     */
    public static Food createBread(int x, int y) {
        return new Food(x, y, BREAD, 20, 30);
    }
    
    public static Food createApple(int x, int y) {
        return new Food(x, y, APPLE, 15, 20);
    }
    
    public static Food createMeal(int x, int y) {
        return new Food(x, y, MEAL, 50, 60);
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getCost() { return cost; }
    public int getHungerRestored() { return hungerRestored; }
    public int getSize() { return size; }
    public int getInteractionRange() { return interactionRange; }
    public String getName() { return name; }
    
    // Setters
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setCost(int cost) {
        this.cost = Math.max(0, cost);
    }
    
    public void setHungerRestored(int hungerRestored) {
        this.hungerRestored = Math.max(0, hungerRestored);
    }
}