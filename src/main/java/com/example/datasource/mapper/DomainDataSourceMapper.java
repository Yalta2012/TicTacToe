package com.example.datasource.mapper;

import com.example.datasource.model.BoardEntity;
import com.example.datasource.model.GameEntity;
import com.example.domain.model.Board;
import com.example.domain.model.Game;

public class DomainDataSourceMapper {
    public GameEntity toData(Game game){
        return new GameEntity(game.getUuid(), toData(game.getBoard()));
    }

    public BoardEntity toData(Board board){
        return new BoardEntity(deepCopy(board.getField()));
    }

    public Game toDomain(GameEntity gameEntity){
        return new Game(gameEntity.getUuid(), toDomain(gameEntity.getBoard()));
    }

    public Board toDomain(BoardEntity boardEntity){
        return new Board(deepCopy(boardEntity.getField()));
    }

    private int[][] deepCopy(int[][] source) {
        int[][] copy = new int[source.length][];
        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i].clone();
        }
        return copy;
    }
}
