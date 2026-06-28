package com.example.datasource.service;

import com.example.datasource.mapper.DomainDataSourceMapper;
import com.example.datasource.repository.GameRepository;
import com.example.domain.exceptions.InvalidMoveException;
import com.example.domain.model.Board;
import com.example.domain.model.Game;
import com.example.domain.service.GameServiceI;
import com.example.domain.exceptions.GameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

public class GameService implements GameServiceI {

    private final GameRepository repository;
    private final DomainDataSourceMapper mapper;

    public GameService(GameRepository repository, DomainDataSourceMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Game newGame() {
        var game = new Game();
        save(game);
        return game;
    }

    @Override
    public Game makeMove(Game game) {
        var prevGame = mapper.toDomain(repository.getByUUID(game.getUuid()).orElseThrow(()->new GameNotFoundException( "Game with UUID " + game.getUuid() + " not found")));
        if(!isValid(prevGame, game)) throw new InvalidMoveException("This move is invalid");
        if(isOver(prevGame)){
            throw new InvalidMoveException("This game is over");
        }
        if(isOver(game)) return game;

        var nextGame = nextMove(game);

        save(nextGame);

        return nextGame ;
    }

    @Override
    public Game getByUUID(UUID uuid) {
        var gameEntity = repository.getByUUID(uuid).orElseThrow(()->new GameNotFoundException( "Game with UUID " + uuid + " not found"));
        return mapper.toDomain(gameEntity);
    }

    @Override
    public boolean isOver(Game game) {
        return isOver(game.getBoard().getField());
    }

    public boolean isOver(int[][] field){
        int [] scores = new int[5];
        boolean full = true;
        for(int i = 0 ; i < 3 ; i++){
            int rowValue = 0;
            for(int j = 0 ; j < 3 ; j++){
                var value = field[i][j];
                if(value == 0) full = false;
                rowValue += value;
                scores[j] += value;
                if(i == j) scores[3] += value;
                if (i + j == 2 ) scores[4] += value;
            }
            if(fullScore(rowValue)) return true;

        }
        for(var i: scores) if(fullScore(i)) return true;
        return full;
    }

    @Override
    public boolean isValid(Game currentGame, Game updatedGame) {
        var current = currentGame.getBoard().getField();
        var updated = updatedGame.getBoard().getField();

        int differences = 0;
        for(int i = 0; differences <= 1&& i < 3; i++){
            for(int j = 0; differences <= 1&& j < 3; j++){
                if(current[i][j] == updated[i][j]) continue;
                if(current[i][j] == 0 && updated[i][j] == 1){
                    differences++;
                    continue;
                }
                return false;
            }
        }
        return differences == 1;
    }


    private boolean fullScore(int value){
        return value == 3 || value == -3;
    }

    private void save(Game game){
        repository.save(mapper.toData(game));
    }

    private Game nextMove(Game game){
        if(isOver(game)) return  game;
        var field = game.getBoard().getField();

        int max = Integer.MIN_VALUE;
        int maxI = -1;
        int maxJ = -1;

        for(int i = 0 ; i < 3; i ++){
            for(int j = 0; j < 3 ; j ++){
                if(field[i][j] == 0){
                    field[i][j] = -1;
                    var score = minimax(field, 0, false);
                    field[i][j] = 0;
                    if(score > max){
                        max = score;
                        maxI = i;
                        maxJ = j;
                    }
                }
            }
        }
        if(maxI != -1 && maxJ != -1)
            field[maxI][maxJ] = -1;
        return game;
    }

    private int minimax(int[][] field, int depth,  boolean bot){
        var cw = checkWin(field);
        if(cw != 0) return cw * (depth - 10);
        if(isBoardFull(field)) return 0;

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i = 0 ; i < 3; i ++){
            for(int j = 0; j < 3 ; j ++){
                if(field[i][j] == 0){
                    field[i][j] = bot ? -1 : 1;
                    var score = minimax(field, depth + 1, !bot);
                    field[i][j] = 0;
                    if(score > max && bot){
                        max = score;
                    }
                    if(score < min && !bot){
                        min = score;
                    }
                }
            }
        }
        return bot ? max : min;
    }


    private int checkWin(int [][] field){
        int [] scores = new int[5];
        for(int i = 0 ; i < 3 ; i++){
            int rowValue = 0;
            for(int j = 0 ; j < 3 ; j++){
                var value = field[i][j];
                rowValue += value;
                scores[j] += value;
                if(i == j) scores[3] += value;
                if (i + j == 2 ) scores[4] += value;
            }
            if(fullScore(rowValue)) return rowValue/3;

        }
        for(var i: scores) if(fullScore(i)) return i/3;
        return 0;
    }


    private boolean isBoardFull(int[][] board) {
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) return false;
            }
        }
        return true;
    }
}
