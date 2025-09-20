package com.cashcollector.entities;

import java.awt.Rectangle;

/**
 * Cash entity that can be collected by the player.
 * Each cash has a value and position in the world.
 */
public class Cash {
    private int x, y;           // Position coordinates
    private int value;          // Cash value when collected
    private int size;           // Size for collision detection
    private boolean collected;  // Whether this cash has been collected
    
    // Constants
    public static final int DEFAULT_SIZE = 15;
    public static final int DEFAULT_VALUE = 10;
    
    /**
     * Creates a new Cash item at the specified position
     */
    public Cash(int x, int y, int value) {
        this.x = x;
        this.y = y;
        this.value = value;
        this.size = DEFAULT_SIZE;
        this.collected = false;
    }
    
    /**
     * Creates a new Cash item with default value
     */
    public Cash(int x, int y) {
        this(x, y, DEFAULT_VALUE);
    }
    
    /**
     * Marks this cash as collected
     */
    public void collect() {
        collected = true;
    }
    
    /**
     * Returns collision rectangle for this cash
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
    
    /**
     * Checks if this cash intersects with another rectangle (like player bounds)
     */
    public boolean intersects(Rectangle other) {
        return !collected && getBounds().intersects(other);
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getValue() { return value; }
    public int getSize() { return size; }
    public boolean isCollected() { return collected; }
    
    // Setters
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setValue(int value) {
        this.value = Math.max(0, value);
    }
}