package com.example.web.model;

import java.util.UUID;

public class GameWeb {
    private final UUID uuid;
    private BoardWeb board;

    public GameWeb(UUID uuid, BoardWeb board) {
        this.uuid = uuid;
        this.board = board;
    }

    public GameWeb() {
        this(UUID.randomUUID(), new BoardWeb());
    }

    public BoardWeb getBoard() {
        return board;
    }

    public void setBoard(BoardWeb board) {
        this.board = board;
    }

    public UUID getUuid() {
        return uuid;
    }
}
