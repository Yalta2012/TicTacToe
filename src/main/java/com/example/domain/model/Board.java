package com.example.domain.model;

public class Board {
    private int [][] field;

    public Board(int[][] field){
        this.field = field;
    }

    public Board(){
        this(new int[3][3]);
    }


    public int[][] getField() {
        return field;
    }

    public void setField(int[][] field) {
        this.field = field;
    }

    public int getValue(int i, int j){
        return field[i][j];
    }
}
