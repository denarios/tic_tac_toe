package com.example;

public class board {
    int size;
    public playingpreice[][] plain;

    public board(int size) {
        this.size = size;
        this.plain = new playingpreice[size][size];
    }

    public void addpeice(int xcordinate, int ycordinate, playingpreice playingpreice) {
        plain[xcordinate][ycordinate] = playingpreice;
    }

    public boolean checkPeice(int xcordinate, int ycordinate) {
        if (plain[xcordinate][ycordinate] == null) {
            return true;
        } else {
            // means already some other peice exist
            return false;
        }
    }

    public boolean isValidMove(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size && plain[x][y] == null;
    }

    public void printArray() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j == size - 1) {
                    System.out.print(
                            plain[i][j] == null ? "0" : plain[i][j].priceType);
                } else {
                    System.out.print(
                            (plain[i][j] == null ? "0" : plain[i][j].priceType) + " -- ");
                }
            }
            System.out.println();
        }
    }

    public boolean CheckWins() {

        // rows check
        for (int i = 0; i < size; i++) {
            playingpreice first = plain[i][0];
            if (first == null)
                continue;

            boolean win = true;
            for (int j = 1; j < size; j++) {
                if (plain[i][j] == null || plain[i][j].priceType != first.priceType) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }

        // column check
        for (int j = 0; j < size; j++) {
            playingpreice first = plain[0][j];
            if (first == null)
                continue;

            boolean win = true;
            for (int i = 1; i < size; i++) {
                if (plain[i][j] == null ||  plain[i][j].priceType != first.priceType) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }

        // diagonal check (left to right)
        playingpreice firstDiagonal = plain[0][0];
        if (firstDiagonal != null) {
            boolean win = true;
            for (int i = 1; i < size; i++) {
                if (plain[i][i] == null ||  plain[i][i].priceType != firstDiagonal.priceType) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }

        // diagonal check (right to left)
        playingpreice secondDiagonal = plain[0][size - 1];
        if (secondDiagonal != null) {
            boolean win = true;
            for (int i = 1; i < size; i++) {
                if (plain[i][i] == null || plain[i][size - i - 1].priceType != secondDiagonal.priceType) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }

        return false;
    }

}
