package com.example.template;

public class gameplay {
    tile[][] board;

    public void createBoard(int x){
        board=new tile[x][x];
    }
    public tile[][] getBoard() {
        return board;
    }
    public void changeColor(int row, int col, String c){
        getBoard()[row][col].changeColor(c);
    }
}
