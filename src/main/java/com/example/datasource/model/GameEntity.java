package com.example.datasource.model;

import java.util.UUID;

public class GameEntity {
    private final UUID uuid;
    private BoardEntity board;

    public GameEntity(UUID uuid, BoardEntity board) {
        this.uuid = uuid;
        this.board = board;
    }

    public GameEntity() {
        this(UUID.randomUUID(), new BoardEntity());
    }

    public BoardEntity getBoard() {
        return board;
    }

    public void setBoard(BoardEntity board) {
        this.board = board;
    }

    public UUID getUuid() {
        return uuid;
    }
}
