package com.assignment.tictactoe.service;

public class BoardImpl implements Board {

    private Piece[][] pieces = new Piece[3][3];

    public BoardImpl() {
        initializeBoard();
    }

    public Piece[][] getPieces() {
        return pieces;
    }

    //open the loop and coding for pieces should be Empty
    @Override
    public void initializeBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                pieces[i][j] = Piece.EMPTY;
            }
        }
    }

    @Override
    public boolean isLegalMove(int row, int col) {
        return pieces[row][col] == Piece.EMPTY;
    }

    @Override
    public void updateMove(int row, int col, Piece piece) {
        pieces[row][col] = piece;
    }

    //coding for mini-max systems
    //the method returns a Winner object if there is a winner
    @Override
    public Winner checkWinner() {
        for (int i = 0; i < 3; i++) {

            if (pieces[i][0] == pieces[i][1] && pieces[i][0] == pieces[i][2] && pieces[i][0] != Piece.EMPTY) {

                return new Winner(pieces[i][0], i, 0, i, 1, i, 2);
            }

            if (pieces[0][i] == pieces[1][i] && pieces[0][i] == pieces[2][i] && pieces[0][i] != Piece.EMPTY) {

                return new Winner(pieces[0][i], 0, i, 1, i, 2, i);
            }

        }

        //Returns a Winner object if a winning condition is found
        //Iterates through each row
        //Checks if all three cells in a column contain the same non-empty piece.
        //If true, returns a Winner object with piece type and column coordinates
        //Iterates through each column
        //Checks if all three cells in a column contain the same non-empty piece
        //If true, returns a Winner object with piece type and column coordinates

        if (pieces[0][0] == pieces[1][1] && pieces[0][0] == pieces[2][2] && pieces[0][0] != Piece.EMPTY) {

            return new Winner(pieces[0][0], 0, 0, 1, 1, 2, 2);
        }
        if (pieces[0][2] == pieces[1][1] && pieces[0][2] == pieces[2][0] && pieces[0][2] != Piece.EMPTY) {

            return new Winner(pieces[0][2], 0, 2, 1, 1, 2, 0);
        }
        //Checks if the top-left, center, and bottom-right cells match
        //Checks if the top-right, center, and bottom-left cells match
        //If either diagonal matches, returns a Winner object with the relevant piece and diagonal coordinates

        return null;   //If no winning condition is found, returns null
    }

    @Override
    public void printBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                System.out.print(pieces[i][j] + " ");
            }

            System.out.println();
        }
    }

    public boolean isBoardFull() {

        for (int i = 0; i < pieces.length; i++) {

            for (int j = 0; j < pieces[i].length; j++) {

                if (pieces[i][j] == Piece.EMPTY) {
                    return false;

                }
            }

        }

        return true;
    }
}
