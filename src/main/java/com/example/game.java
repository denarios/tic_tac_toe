package com.example;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class game {
    board board;
    Deque<Player> players;
    public game(){
        this.players = new LinkedList<>();
        playingpeiceX cross = new playingpeiceX();
        String first = "pranjal";
        Player crossplayer = new Player(first, cross);
        this.players.add(crossplayer);
        playingpeiceO zero = new playingpeiceO();
        Player zeroPlayer = new Player("Deepam",zero);
        this.players.add(zeroPlayer);
        this.board = new board(3);
        startGame();
    }

   public String startGame() {

    Scanner sc = new Scanner(System.in);
    int totalMoves = board.size * board.size;

    while (totalMoves > 0) {

        Player first = players.pollFirst();
        players.addLast(first);

        int x, y;

        while (true) {
            System.out.println(first.getNames() + " enter row and column:");
            x = sc.nextInt();
            y = sc.nextInt();

            if (board.isValidMove(x, y)) {
                break;
            } else {
                System.out.println("Invalid move, try again");
            }
        }

        board.addpeice(x, y, first.getPeiceType());
        board.printArray();
        totalMoves--;

        if (board.CheckWins()) {
            return first.getNames() + "wins the match";
        }
    }

    return "Tie";
   }


}
