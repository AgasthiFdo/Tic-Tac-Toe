package com.assignment.tictactoe.service;

public interface BoardUI {

    void update(int row, int col, Piece piece);

    //win , loss or tie notification
    void NotifyWinner(Piece winner);
}
