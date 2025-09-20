package com.cashcollector.entities;

import java.awt.Rectangle;
import java.util.Random;

/**
 * Enemy entity that can steal cash from the player.
 * Enemies move randomly around the world and reduce player's carried cash on collision.
 */
public class Enemy {
    private int x, y;           // Position coordinates
    private int size;           // Size for collision detection
    private int speed;          // Movement speed
    private int direction;      // Current movement direction (0-3: up, right, down, left)
    private int cashStolen;     // Amount of cash stolen per collision
    private int changeDirectionTimer; // Timer for changing direction
    private Random random;      // Random number generator for movement
    
    // Constants
    public static final int DEFAULT_SIZE = 25;
    public static final int DEFAULT_SPEED = 2;
    public static final int DEFAULT_CASH_STOLEN = 5;
    public static final int DIRECTION_CHANGE_INTERVAL = 60; // frames
    
    /**
     * Creates a new Enemy at the specified position
     */
    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.speed = DEFAULT_SPEED;
        this.cashStolen = DEFAULT_CASH_STOLEN;
        this.random = new Random();
        this.direction = random.nextInt(4);
        this.changeDirectionTimer = 0;
    }
    
    /**
     * Updates enemy movement and behavior
     */
    public void update(int worldWidth, int worldHeight) {
        // Change direction periodically
        changeDirectionTimer++;
        if (changeDirectionTimer >= DIRECTION_CHANGE_INTERVAL) {
            direction = random.nextInt(4);
            changeDirectionTimer = 0;
        }
        
        // Move based on current direction
        int dx = 0, dy = 0;
        switch (direction) {
            case 0: dy = -speed; break; // Up
            case 1: dx = speed; break;  // Right
            case 2: dy = speed; break;  // Down
            case 3: dx = -speed; break; // Left
        }
        
        // Calculate new position
        int newX = x + dx;
        int newY = y + dy;
        
        // Bounce off walls by changing direction
        if (newX < 0 || newX > worldWidth - size) {
            direction = (direction == 1) ? 3 : (direction == 3) ? 1 : direction;
        } else {
            x = newX;
        }
        
        if (newY < 0 || newY > worldHeight - size) {
            direction = (direction == 0) ? 2 : (direction == 2) ? 0 : direction;
        } else {
            y = newY;
        }
    }
    
    /**
     * Checks collision with player and steals cash if collision occurs
     * Returns amount of cash stolen
     */
    public int stealCashFromPlayer(Player player) {
        if (getBounds().intersects(player.getBounds())) {
            int stolen = Math.min(cashStolen, player.getCashCarried());
            if (stolen > 0) {
                // Steal cash (this would need to be implemented in Player class)
                // For now, return the amount that should be stolen
                return stolen;
            }
        }
        return 0;
    }
    
    /**
     * Returns collision rectangle for this enemy
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
    
    /**
     * Checks if this enemy intersects with another rectangle
     */
    public boolean intersects(Rectangle other) {
        return getBounds().intersects(other);
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getSize() { return size; }
    public int getSpeed() { return speed; }
    public int getCashStolen() { return cashStolen; }
    public int getDirection() { return direction; }
    
    // Setters
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setSpeed(int speed) {
        this.speed = Math.max(0, speed);
    }
    
    public void setCashStolen(int cashStolen) {
        this.cashStolen = Math.max(0, cashStolen);
    }
}