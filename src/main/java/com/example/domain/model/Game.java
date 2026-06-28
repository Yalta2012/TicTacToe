package com.example.domain.model;

import java.util.UUID;

public class Game {
    private final UUID uuid;
    private Board board;

    public Game(UUID uuid, Board board){
        this.uuid = uuid;
        this.board = board;
    }

    public Game(){
        this(UUID.randomUUID(), new Board());
    }
    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public UUID getUuid() {
        return uuid;
    }



}
