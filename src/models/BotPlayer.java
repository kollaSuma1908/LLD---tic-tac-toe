package models;

import java.util.List;

public class BotPlayer extends Player {

    public BotPlayer(String playerName, char symbol) {
        super(playerName, symbol);
    }

    // Returns best move based on simple logic
    public int chooseSmartMove(Board board, List<Integer> availablePositions, char opponentSymbol) {
        // 1. Check if bot can win in next move
        for (int pos : availablePositions) {
            board.setSymbol(pos, this.getSymbol());
            if (board.checkWin(this.getSymbol())) {
                board.setSymbol(pos, (char) ('0' + pos)); // reset after check
                return pos;
            }
            board.setSymbol(pos, (char) ('0' + pos)); // reset after check
        }

        // 2. Block opponent's winning move
        for (int pos : availablePositions) {
            board.setSymbol(pos, opponentSymbol);
            if (board.checkWin(opponentSymbol)) {
                board.setSymbol(pos, (char) ('0' + pos)); // reset after check
                return pos;
            }
            board.setSymbol(pos, (char) ('0' + pos)); // reset after check
        }

        // 3. Otherwise pick random position
        int randomIndex = (int) (Math.random() * availablePositions.size());
        return availablePositions.get(randomIndex);
    }
}
