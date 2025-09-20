package com.cashcollector.game;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main game class that manages the game loop, timing, and coordination
 * between game state and UI components.
 */
public class Game implements ActionListener {
    
    // Game timing constants
    public static final int TARGET_FPS = 60;
    public static final int FRAME_DELAY = 1000 / TARGET_FPS; // ~16ms
    
    // Game components
    private GameState gameState;
    private Timer gameTimer;
    private boolean[] keyStates;
    private boolean interactPressed;
    private boolean purchasePressed;
    private boolean paused;
    
    // Game loop state
    private boolean running;
    private long lastFrameTime;
    private int frameCount;
    private long lastFpsTime;
    private int currentFps;
    
    /**
     * Creates a new Game instance
     */
    public Game() {
        this.gameState = new GameState();
        this.keyStates = new boolean[8]; // WASD + Arrow keys
        this.interactPressed = false;
        this.purchasePressed = false;
        this.paused = false;
        this.running = false;
        
        // Initialize timing
        this.lastFrameTime = System.currentTimeMillis();
        this.lastFpsTime = lastFrameTime;
        this.frameCount = 0;
        this.currentFps = 0;
        
        // Create game timer
        this.gameTimer = new Timer(FRAME_DELAY, this);
    }
    
    /**
     * Starts the game loop
     */
    public void start() {
        if (!running) {
            running = true;
            gameTimer.start();
        }
    }
    
    /**
     * Stops the game loop
     */
    public void stop() {
        if (running) {
            running = false;
            gameTimer.stop();
        }
    }
    
    /**
     * Pauses or unpauses the game
     */
    public void togglePause() {
        paused = !paused;
    }
    
    /**
     * Resets the game to initial state
     */
    public void resetGame() {
        gameState.resetGame();
        clearInputStates();
    }
    
    /**
     * Main game loop - called by Swing Timer
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!running || paused) return;
        
        long currentTime = System.currentTimeMillis();
        
        // Update game state
        update();
        
        // Calculate FPS
        calculateFPS(currentTime);
        
        // Reset single-press inputs
        resetSinglePressInputs();
        
        lastFrameTime = currentTime;
    }
    
    /**
     * Updates the game state
     */
    private void update() {
        gameState.update(keyStates, interactPressed, purchasePressed);
    }
    
    /**
     * Calculates current FPS
     */
    private void calculateFPS(long currentTime) {
        frameCount++;
        if (currentTime - lastFpsTime >= 1000) { // Update FPS every second
            currentFps = frameCount;
            frameCount = 0;
            lastFpsTime = currentTime;
        }
    }
    
    /**
     * Resets inputs that should only register once per press
     */
    private void resetSinglePressInputs() {
        // Only reset after a short delay to ensure the input is processed
        interactPressed = false;
        purchasePressed = false;
    }
    
    /**
     * Clears all input states
     */
    private void clearInputStates() {
        for (int i = 0; i < keyStates.length; i++) {
            keyStates[i] = false;
        }
        interactPressed = false;
        purchasePressed = false;
    }
    
    // Input handling methods (to be called by UI components)
    
    /**
     * Sets the state of a movement key
     * @param keyIndex 0=W, 1=A, 2=S, 3=D, 4=UP, 5=LEFT, 6=DOWN, 7=RIGHT
     * @param pressed true if key is pressed, false if released
     */
    public void setKeyState(int keyIndex, boolean pressed) {
        if (keyIndex >= 0 && keyIndex < keyStates.length) {
            keyStates[keyIndex] = pressed;
        }
    }
    
    /**
     * Triggers interaction (bank deposit)
     */
    public void triggerInteract() {
        interactPressed = true;
    }
    
    /**
     * Triggers purchase (food buying)
     */
    public void triggerPurchase() {
        purchasePressed = true;
    }
    
    /**
     * Handles key press events
     */
    public void handleKeyPress(int keyCode) {
        switch (keyCode) {
            case 87: // W
                setKeyState(0, true);
                break;
            case 65: // A
                setKeyState(1, true);
                break;
            case 83: // S
                setKeyState(2, true);
                break;
            case 68: // D
                setKeyState(3, true);
                break;
            case 38: // UP
                setKeyState(4, true);
                break;
            case 37: // LEFT
                setKeyState(5, true);
                break;
            case 40: // DOWN
                setKeyState(6, true);
                break;
            case 39: // RIGHT
                setKeyState(7, true);
                break;
            case 69: // E (interact)
                triggerInteract();
                break;
            case 70: // F (purchase)
                triggerPurchase();
                break;
            case 32: // SPACE (pause)
                togglePause();
                break;
            case 82: // R (restart)
                if (gameState.isGameOver()) {
                    resetGame();
                }
                break;
            case 27: // ESC (exit)
                // This will be handled by the UI layer
                break;
        }
    }
    
    /**
     * Handles key release events
     */
    public void handleKeyRelease(int keyCode) {
        switch (keyCode) {
            case 87: // W
                setKeyState(0, false);
                break;
            case 65: // A
                setKeyState(1, false);
                break;
            case 83: // S
                setKeyState(2, false);
                break;
            case 68: // D
                setKeyState(3, false);
                break;
            case 38: // UP
                setKeyState(4, false);
                break;
            case 37: // LEFT
                setKeyState(5, false);
                break;
            case 40: // DOWN
                setKeyState(6, false);
                break;
            case 39: // RIGHT
                setKeyState(7, false);
                break;
        }
    }
    
    // Getters for UI components
    public GameState getGameState() { return gameState; }
    public boolean isRunning() { return running; }
    public boolean isPaused() { return paused; }
    public int getCurrentFps() { return currentFps; }
    public int getTargetFps() { return TARGET_FPS; }
}