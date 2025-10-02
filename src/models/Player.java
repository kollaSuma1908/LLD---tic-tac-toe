package models;

public class Player {
    private char symbol;
    private String playerName;
    public Player(String playerName,char symbol){
        this.playerName = playerName;
        this.symbol = symbol;
    }
    public String getPlayerName(){
        return playerName;
    }
    public char getSymbol(){
        return symbol;
    }

    //setters are optional
    public void setSymbol(char symbol){
        this.symbol = symbol;
    }
    public void setName(String name){
        this.playerName = name;
    }
    
}
