# 🎮 LLD: Tic Tac Toe – Java Console Game

A simple and fun **Tic Tac Toe** game built in Java.
Play against another player or challenge a bot 🤖 in the terminal!

---

## ✨ Features

* ✅ 2-player mode (human vs. human)
* 🤖 Bot mode (human vs. computer with random move logic)
* 🔁 "Play again" option without restarting
* 🔒 Input validation for position and symbols
* 🧠 Easy to extend with smarter AI logic

---

## 📁 Project Structure

```
├── main/
│   └── TicTacToeGame.java         # Entry point of the application
├── game/
│   └── TicTacToeController.java   # Core game loop and logic
├── models/
│   ├── Board.java                 # Board representation and logic
│   ├── Player.java                # Player class
│   └── BotPlayer.java             # Bot logic (random move)
```

---

## 🚀 How to Run

### 📌 Requirements:

* Java 8 or higher installed

### ▶️ Steps:

1. **Clone or download the project**

   ```bash
   git clone https://github.com/KollaSuma1908/tic-tac-toe-java.git
   cd tic-tac-toe-java
   ```

2. **Compile the code**

   ```bash
   javac main/TicTacToeGame.java
   ```

3. **Run the game**

   ```bash
   java main.TicTacToeGame
   ```

---

## 🎮 Gameplay

* Enter player names and symbols (X or O).
* Choose to play against another player or a bot.
* Players take turns entering positions (1–9) on the board.
* The game detects wins, draws, and invalid moves.
* Option to play again after each game.

---

## 🧠 Bot Logic

The current bot randomly selects a valid move.
You can improve it with logic like:

* Blocking opponent’s winning move
* Picking a winning move if available

---

## 📌 Example Board Layout

```
1 | 2 | 3
---------
4 | 5 | 6
---------
7 | 8 | 9
```

Players input the number corresponding to where they want to place their symbol.

---

## 📜 License

This project is open-source and free to use.

---

## 🙋‍♂️ Author

**Kolla Suma**
GitHub: [@KollaSuma1908](https://github.com/KollaSuma1908)

---
