# Cash Collector Survival Game

A Java desktop survival game where players collect cash, manage hunger, and survive as long as possible.

## 🎮 Gameplay

- **Objective**: Survive as long as possible by managing your hunger
- **Collect** green cash squares scattered around the world
- **Deposit** your cash at the bank (gray building) to keep it safe
- **Buy food** at shops (red buildings) to restore hunger
- **Avoid** orange enemies that steal your cash on contact
- **Watch** your hunger bar - game over when it reaches zero!

## Features

-  Player movement with WASD or arrow keys
-  Cash collection and banking system  
-  Multiple food types with different prices and hunger restoration
-  Enemy AI that moves randomly and steals cash
-  Hunger system that decreases over time
-  High score tracking
-  Game over and restart functionality
-  Pause/resume capability
-  Comprehensive UI with HUD elements

##  Project Structure

```
src/
├── main/
│   └── java/
│       └── com/
│           └── cashcollector/
│               ├── entities/        # Game entities (Player, Cash, Bank, Food, Enemy)
│               ├── game/           # Game engine and mechanics
│               ├── ui/             # Swing UI components
│               └── Main.java       # Application entry point
```

## How to Run

### Option 1: Using the batch file (Windows)
```batch
run.bat
```

### Option 2: Manual compilation
```bash

javac -d build -cp src src/main/java/com/cashcollector/**/*.java


java -cp build com.cashcollector.Main
```

### Option 3: Using JAR file (if available)
```bash
java -jar cash-collector.jar
```

## 🎮 Game Controls

| Key | Action |
|-----|--------|
| **WASD** or **Arrow Keys** | Move player |
| **E** | Deposit cash at bank |
| **F** | Buy food at shop |
| **SPACE** | Pause/Resume game |
| **R** | Restart (when game over) |
| **F1** | Start game |
| **ESC** | Exit game |

## 🏪 Game Elements

- **Blue Square** 🔵 - Player character
- **Green Squares** 🟢 - Cash items (shows value)
- **Gray Building** ⬜ - Bank (deposit cash here)
- **Red Buildings** 🔴 - Food shops (buy food here)
- **Orange Circles** 🟠 - Enemies (avoid them!)

## 📊 Food Types

| Food | Cost | Hunger Restored |
|------|------|----------------|
| Bread | $20 | 30 points |
| Apple | $15 | 20 points |
| Meal | $50 | 60 points |

## 🎯 Game Mechanics

- **Hunger Decay**: Decreases by 1 point every 3 seconds
- **Cash Spawning**: New cash appears randomly when count drops below 10
- **Enemy Behavior**: Enemies move randomly and change direction periodically
- **Collision Detection**: Precise rectangle-based collision system
- **Score System**: Tracks survival time in seconds

## 🛠️ Technical Details

- **Language**: Java (JDK 8+ compatible)
- **Framework**: Java Swing for GUI
- **Architecture**: Entity-based game design with separation of concerns
- **Design Patterns**: Observer pattern for game state, MVC for UI

## 🎓 Learning Objectives

This project demonstrates:
- **Object-Oriented Programming**: Classes, inheritance, encapsulation
- **Game Development**: Game loops, collision detection, state management
- **Java Swing**: GUI programming, event handling, custom drawing
- **Software Architecture**: Clean code structure, separation of concerns

## 🚧 Future Enhancements

- [ ] Save/load high scores to file
- [ ] Multiple difficulty levels
- [ ] Power-ups and special items
- [ ] Sound effects and background music
- [ ] Improved graphics and animations
- [ ] Multi-level progression system

## 📄 License

This project is for educational purposes. Feel free to use and modify for learning Java and game development concepts.