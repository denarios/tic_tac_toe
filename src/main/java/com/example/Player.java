package com.example;

public class Player {
    private String name;
    private playingpreice piece;

    public Player(String name,playingpreice piece){
        this.name = name;
        this.piece = piece;
    }
    public String getNames(){
        return name;
    }
    public playingpreice getPeiceType(){
        return piece;
    }
}
