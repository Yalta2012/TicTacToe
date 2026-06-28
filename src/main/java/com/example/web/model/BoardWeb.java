package com.example.web.model;

public class BoardWeb {
    private int [][] field = new int[3][3];

    public BoardWeb(int[][] field){
        this.field = field;
    }

    public BoardWeb(){
        this(new int[3][3]);
    }

    public int[][] getField() {
        return field;
    }

    public void setField(int[][] field) {
        this.field = field;
    }
}
