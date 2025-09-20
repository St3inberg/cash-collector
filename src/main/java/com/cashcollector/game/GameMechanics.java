package com.cashcollector.game;

import com.cashcollector.entities.*;
import java.util.List;
import java.util.Iterator;

/**
 * Utility class containing game mechanics like collision detection,
 * interactions, and game state updates.
 */
public class GameMechanics {
    
    /**
     * Handles cash collection - checks for collisions between player and cash items
     * Removes collected cash from the list and adds value to player
     */
    public static void handleCashCollection(Player player, List<Cash> cashList) {
        Iterator<Cash> cashIterator = cashList.iterator();
        while (cashIterator.hasNext()) {
            Cash cash = cashIterator.next();
            if (!cash.isCollected() && cash.intersects(player.getBounds())) {
                player.collectCash(cash.getValue());
                cash.collect();
                cashIterator.remove(); // Remove collected cash from the world
            }
        }
    }
    
    /**
     * Handles bank interaction - player deposits cash when near bank and 'E' is pressed
     */
    public static boolean handleBankInteraction(Player player, Bank bank, boolean interactPressed) {
        if (bank.canInteract(player)) {
            if (interactPressed && player.getCashCarried() > 0) {
                int deposited = player.depositCash();
                bank.deposit(deposited);
                return true; // Interaction successful
            }
        }
        return false;
    }
    
    /**
     * Handles food purchase - player buys food when near shop and 'F' is pressed
     */
    public static boolean handleFoodPurchase(Player player, Food food, Bank bank, boolean purchasePressed) {
        if (food.canInteract(player)) {
            if (purchasePressed && bank.getBalance() >= food.getCost()) {
                if (food.purchase(bank)) {
                    player.eat(food.getHungerRestored());
                    return true; // Purchase successful
                }
            }
        }
        return false;
    }
    
    /**
     * Handles enemy interactions - enemies steal cash from player on collision
     */
    public static void handleEnemyInteractions(Player player, List<Enemy> enemies) {
        for (Enemy enemy : enemies) {
            if (enemy.intersects(player.getBounds())) {
                int stolen = Math.min(enemy.getCashStolen(), player.getCashCarried());
                if (stolen > 0) {
                    player.loseCash(stolen);
                }
            }
        }
    }
    
    /**
     * Updates all enemies in the game
     */
    public static void updateEnemies(List<Enemy> enemies, int worldWidth, int worldHeight) {
        for (Enemy enemy : enemies) {
            enemy.update(worldWidth, worldHeight);
        }
    }
    
    /**
     * Processes player movement based on input
     */
    public static void handlePlayerMovement(Player player, boolean[] keys, int worldWidth, int worldHeight) {
        int dx = 0, dy = 0;
        
        // WASD or Arrow key movement
        if (keys[0] || keys[4]) dy = -1; // W or UP
        if (keys[1] || keys[5]) dx = -1; // A or LEFT  
        if (keys[2] || keys[6]) dy = 1;  // S or DOWN
        if (keys[3] || keys[7]) dx = 1;  // D or RIGHT
        
        if (dx != 0 || dy != 0) {
            player.move(dx, dy, worldWidth, worldHeight);
        }
    }
    
    /**
     * Decreases player hunger over time
     */
    public static void processHungerDecay(Player player, long currentTime, long lastHungerDecay, long hungerDecayInterval) {
        // This method signature needs to be called from the main game loop
        // The actual hunger decay timing is handled in the main game class
    }
    
    /**
     * Checks if game is over (player hunger <= 0)
     */
    public static boolean isGameOver(Player player) {
        return !player.isAlive();
    }
    
    /**
     * Calculates distance between two points
     */
    public static double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    
    /**
     * Checks if a point is within a rectangular area
     */
    public static boolean isPointInRect(int pointX, int pointY, int rectX, int rectY, int rectWidth, int rectHeight) {
        return pointX >= rectX && pointX <= rectX + rectWidth && 
               pointY >= rectY && pointY <= rectY + rectHeight;
    }
    
    /**
     * Checks if player can interact with bank (near bank and has cash)
     */
    public static boolean canInteractWithBank(Player player, Bank bank) {
        return bank.canInteract(player) && player.getCashCarried() > 0;
    }
    
    /**
     * Checks if player can purchase from food shop (near shop and has money)
     */
    public static boolean canPurchaseFood(Player player, Food food, Bank bank) {
        return food.canInteract(player) && bank.getBalance() >= food.getCost();
    }
    
    /**
     * Gets the nearest food shop that player can interact with
     */
    public static Food getNearestInteractableFood(Player player, List<Food> foodShops, Bank bank) {
        for (Food food : foodShops) {
            if (food.canInteract(player)) {
                return food;
            }
        }
        return null;
    }
}