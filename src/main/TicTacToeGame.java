package main;

import java.util.*;
import models.Player;
import models.BotPlayer;
import game.TicTacToeController;

public class TicTacToeGame {
    public static void main(String[] args) {
        System.out.println("🎮 Welcome to Tic Tac Toe!");
        Scanner in = new Scanner(System.in);

        System.out.println("Please provide player1 name:");
        String player1Name = in.nextLine();

        // Input symbol with validation
        char symbol = 'X'; // default
        while (true) {
            System.out.println("Please choose the symbol for " + player1Name + " (X or O):");
            String symbolInput = in.nextLine().trim().toUpperCase();
            if (!symbolInput.isEmpty() && (symbolInput.charAt(0) == 'X' || symbolInput.charAt(0) == 'O')) {
                symbol = symbolInput.charAt(0);
                break;
            } else {
                System.out.println("❌ Invalid symbol! Please enter X or O.");
            }
        }

        Player player1 = new Player(player1Name, symbol);

        // Decide opponent type
        Player player2;
        while (true) {
            System.out.println("Do you want to play against a Bot or a Human? (Enter 'Bot' or 'Human'):");
            String opponentType = in.nextLine().trim().toLowerCase();

            if (opponentType.equals("bot")) {
                char botSymbol = (symbol == 'X') ? 'O' : 'X';
                player2 = new BotPlayer("Bot", botSymbol);
                System.out.println("✅ You are playing against the Bot!");
                break;
            } else if (opponentType.equals("human")) {
                System.out.println("Please provide player2 name:");
                String player2Name = in.nextLine();
                char symbol2 = (symbol == 'X') ? 'O' : 'X';
                player2 = new Player(player2Name, symbol2);
                break;
            } else {
                System.out.println("❌ Invalid input! Please enter 'Bot' or 'Human'.");
            }
        }

        // Start the game
        TicTacToeController game = new TicTacToeController(player1, player2);
        boolean playAgain = true;

        while (playAgain) {
            game.replay(); // resets board + starts game

            System.out.println("🔁 Do you want to play again? (Y/N)");
            String response = in.nextLine().trim().toUpperCase();

            while (!response.equals("Y") && !response.equals("N")) {
                System.out.println("❌ Invalid input! Please enter Y or N:");
                response = in.nextLine().trim().toUpperCase();
            }

            playAgain = response.equals("Y");
        }

        System.out.println("👋 Thanks for playing! Goodbye!");
        in.close();
    }
}
