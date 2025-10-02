package models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    char[] boardValues = {'1','2','3','4','5','6','7','8','9'};

    public void setSymbol(int position,char symbol){
            boardValues[position-1] = symbol;
    }

    public Boolean isValidMove(int position){
        char c = boardValues[position-1];
        return c!='X' && c!='O';
    }

    public void resetBoard(){
        boardValues = new char[]{'1','2','3','4','5','6','7','8','9'};
    }

    public String display(){
        String displayBoard = "";
        int count = 0;
        for(int i = 0;i<boardValues.length;i++){
            displayBoard+=boardValues[i];
            count++;
            if(count == 3 && i != boardValues.length-1){
                displayBoard+="\n";
                displayBoard+="------";
                displayBoard+="\n";
                count = 0;
            }else{
                if(i != boardValues.length-1)
                    displayBoard+="|";
            }
        }
        return displayBoard;
    }

    public boolean checkWin(char symbol){
         int[][] winningPatterns = {
            {1,2,3},
            {4,5,6},
            {7,8,9},
            {1,4,7},
            {2,5,8},
            {3,6,9},
            {1,5,9},
            {3,5,7}
        };
        for(int[] pattern:winningPatterns){
            if(boardValues[pattern[0]-1] == symbol && boardValues[pattern[1]-1] == symbol && boardValues[pattern[2]-1] == symbol){
                return true;
            }
        }
        return false;

    }

    public boolean isBoardFull(){
        for(int i = 0;i<boardValues.length;i++){
            char c = boardValues[i];
            if(c !='X' && c!='O'){
                return false;
            }
        }
        return true;
    }

    public List<Integer> getAvailablePositions() {
        List<Integer> available = new ArrayList<>();
        for (int i = 0; i < boardValues.length; i++) {
            if (boardValues[i] != 'X' && boardValues[i] != 'O') {
                available.add(i + 1); // because positions are 1-based (1 to 9)
            }
        }
        return available;
    }
    
    
}
