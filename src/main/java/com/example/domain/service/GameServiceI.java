package com.example.domain.service;

import com.example.domain.model.Game;

import java.util.UUID;

public interface GameServiceI {
    Game makeMove(Game game);
    boolean isOver(Game game);
    boolean isValid(Game currentGame, Game updatedGame);
    Game getByUUID(UUID uuid);
    Game newGame();
}
