package game;

import java.util.*;

import models.Board;
import models.BotPlayer;
import models.Player;

public class TicTacToeController {
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    Board board;
    Scanner input = new Scanner(System.in); 

    public TicTacToeController(Player player1, Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        board = new Board();
    }

    public void startGame() {
        System.out.println("Hi! Let’s play Tic Tac Toe 🎮");
        System.out.println(board.display());

        while (!checkWinner(currentPlayer.getSymbol()) && !isGameDraw()) {
            int position;

            if (currentPlayer instanceof BotPlayer) {
                System.out.println("🤖 Bot " + currentPlayer.getPlayerName() + " is making a move...");
                BotPlayer bot = (BotPlayer) currentPlayer;
                List<Integer> available = board.getAvailablePositions(); // 👈 This must exist in Board

                // Get opponent's symbol to block if needed
                char opponentSymbol = (currentPlayer == player1) ? player2.getSymbol() : player1.getSymbol();

                // Use smarter move selection
                position = bot.chooseSmartMove(board, available, opponentSymbol); // 👈 Updated
                System.out.println("Bot chose position: " + position);
            } else {
                System.out.println("It's your turn " + currentPlayer.getPlayerName() + " — choose a position (1-9):");
                if (!input.hasNextInt()) {
                    System.out.println("❌ Please enter a valid number.");
                    input.next(); // discard invalid
                    continue;
                }
                position = input.nextInt();
                if (position < 1 || position > 9) {
                    System.out.println("❌ Invalid input! Please choose a number from 1 to 9.");
                    continue;
                }
            }

            makeMove(position);
        }
    }

    private void makeMove(int position){
        if(board.isValidMove(position)){
            board.setSymbol(position, currentPlayer.getSymbol());
            System.out.println(board.display());
            if(checkWinner(currentPlayer.getSymbol())){
                System.out.println("🎉 Hooray, the winner is " + currentPlayer.getPlayerName());
            } else if(isGameDraw()){
                System.out.println("🤝 The game is a draw.");
            } else {
                switchPlayer();
            }
        } else {
            System.out.println("That position is already filled! Try another.");
        }
    }

    private void switchPlayer(){
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private boolean checkWinner(char symbol){
        return board.checkWin(symbol);
    }

    private boolean isGameDraw(){
        return board.isBoardFull();
    }

    public void replay(){
        board.resetBoard();
        startGame();
    }
}
