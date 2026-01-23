# Tic Tac Toe Game

A classic console-based Tic Tac Toe game implemented in Java for two players.

## 📋 Overview

This is a simple yet complete implementation of the traditional Tic Tac Toe game where two players (X and O) take turns placing their marks on a 3x3 grid. The first player to get three marks in a row (horizontally, vertically, or diagonally) wins the game.

## 🎮 Features

- **Two-player gameplay** - Players alternate between X and O
- **Interactive console interface** - Clear visual board representation
- **Input validation** - Handles invalid inputs and occupied slots
- **Win detection** - Automatically detects wins and draws
- **Round tracking** - Displays current round number
- **Error handling** - Graceful handling of invalid user inputs

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any Java IDE (Eclipse, IntelliJ IDEA, VS Code) or command line

### Running the Game

#### Option 1: Using an IDE
1. Open the project in your Java IDE
2. Navigate to `src/gamePackage/TicTacToeMain.java`
3. Run the main method

#### Option 2: Using Command Line
```bash
# Navigate to the project directory
cd TicTacToeGame

# Compile the Java files
javac -d bin src/gamePackage/*.java

# Run the game
java -cp bin gamePackage.TicTacToeMain
```

## 🎯 How to Play

1. The game starts with an empty 3x3 board numbered 1-9
2. Player X goes first
3. Enter a number (1-9) to place your mark in the corresponding position:
   ```
   |---|---|---|
   | 1 | 2 | 3 |
   |---|---|---|
   | 4 | 5 | 6 |
   |---|---|---|
   | 7 | 8 | 9 |
   |---|---|---|
   ```
4. Players alternate turns until someone wins or the board is full
5. Win by getting three marks in a row (horizontal, vertical, or diagonal)

## 📁 Project Structure

```
TicTacToeGame/
├── src/
│   └── gamePackage/
│       ├── TicTacToeMain.java    # Main class - handles user interaction
│       └── TicTacToeGame.java    # Game logic - board display and win checking
└── README.md                     # This file
```

## 🔧 Code Architecture

### TicTacToeMain.java
- **Purpose**: Entry point and user interaction management
- **Key Features**:
  - Game initialization and main loop
  - User input handling and validation
  - Turn management and round tracking
  - Exception handling for invalid inputs

### TicTacToeGame.java
- **Purpose**: Core game logic and board management
- **Key Features**:
  - Board state management
  - Win condition checking (8 possible winning patterns)
  - Board display formatting
  - Draw detection

## 🎨 Sample Gameplay

```
=================================
        TIC TAC TOE GAME
          GAME STARTS
=================================

Welcome to the Ultimate Tic Tac Toe Challenge!
Two players. One board. One winner.

|---|---|---|
| 1 | 2 | 3 |
|---|---|---|
| 4 | 5 | 6 |
|---|---|---|
| 7 | 8 | 9 |
|---|---|---|

Round 1 - X's turn. Enter slot number: 5

|---|---|---|
| 1 | 2 | 3 |
|---|---|---|
| 4 | X | 6 |
|---|---|---|
| 7 | 8 | 9 |
|---|---|---|

Round 2 - O's turn. Enter slot number: 1
...
```

## 🛠️ Technical Details

- **Language**: Java
- **Java Version**: Compatible with JDK 8+
- **IDE**: Eclipse (project files included)
- **Package**: `gamePackage`
- **Dependencies**: None (uses only Java standard library)

## 🎓 Learning Objectives

This project demonstrates:
- Object-oriented programming principles
- Array manipulation and 2D logic representation
- User input validation and exception handling
- Game state management
- Algorithm implementation (win detection)
- Clean code practices and documentation

## 🤝 Contributing

This is a learning project. Feel free to fork and enhance with features like:
- AI opponent
- GUI interface
- Score tracking
- Different board sizes
- Network multiplayer

---

**Enjoy the game!** 🎉



