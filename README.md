# Rock Paper Scissors Game ✂️📄🪨

A simple yet effective Java console application that allows you to play the classic **Rock, Paper, Scissors** game against the computer.

## 📖 What is Rock Paper Scissors?

Rock Paper Scissors is a classic hand game usually played between two people, in which each player simultaneously forms one of three shapes with an outstretched hand. These shapes are "rock" (a closed fist), "paper" (a flat hand), and "scissors" (a fist with the index and middle fingers extended, forming a V). 

The rules are simple:
- **Rock** crushes Scissors (Rock wins)
- **Scissors** cuts Paper (Scissors wins)
- **Paper** covers Rock (Paper wins)
- If both players choose the same shape, the game is tied.

## 🎯 Project Purpose

The main objective of this project is to implement an interactive command-line game using Java, demonstrating basic control flow, random number generation, and user input parsing.

When a user runs the game, the application:
1. **Prompts the user** to make a move by typing `rock`, `paper`, or `scissors`.
2. **Generates a random move** for the computer (the "enemy").
3. **Evaluates the outcome**, prints the round result, and keeps a running score.
4. Allows the player to continuously play until they enter **`q`** to quit, at which point the final winner is declared.

## 🚀 How to Run

Follow these steps to run the application on your local machine:

### Prerequisites
- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) must be installed on your system.

### Steps
1. **Clone the repository** (or download the source code):
   ```bash
   git clone https://github.com/Kaaner4x/scissors-paper-rock.git
   ```
2. **Navigate to the source directory**:
   ```bash
   cd RPSGame/src
   ```
3. **Compile the application**:
   ```bash
   javac game/Program.java
   ```
4. **Run the application**:
   ```bash
   java game.Program
   ```
5. **Usage**: The console will prompt you with `Move:`. Type your choice (`rock`, `paper`, or `scissors`) and press "Enter". Type `q` to exit the game.

## 📄 License

This project is licensed under the [MIT License](LICENSE). See the `LICENSE` file for details.
