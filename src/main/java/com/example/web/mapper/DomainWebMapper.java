package com.example.web.mapper;


import com.example.domain.model.Board;
import com.example.domain.model.Game;
import com.example.web.model.BoardWeb;
import com.example.web.model.GameWeb;
import org.springframework.stereotype.Component;

public class DomainWebMapper {
    public GameWeb toWeb(Game game){
        return new GameWeb(game.getUuid(), toWeb(game.getBoard()));
    }

    public BoardWeb toWeb(Board board){
        return new BoardWeb(deepCopy(board.getField()));
    }

    public Game toDomain(GameWeb gameWeb){
        return new Game(gameWeb.getUuid(), toDomain(gameWeb.getBoard()));
    }

    public Board toDomain(BoardWeb boardWeb){
        return new Board(deepCopy(boardWeb.getField()));
    }

    private int[][] deepCopy(int[][] source) {
        int[][] copy = new int[source.length][];
        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i].clone();
        }
        return copy;
    }
}
