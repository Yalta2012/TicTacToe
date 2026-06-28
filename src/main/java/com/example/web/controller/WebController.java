package com.example.web.controller;

import com.example.datasource.service.GameService;
import com.example.domain.exceptions.InvalidMoveException;
import com.example.domain.model.Game;
import com.example.domain.exceptions.GameNotFoundException;
import com.example.web.mapper.DomainWebMapper;
import com.example.web.model.GameWeb;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/game")
public class WebController {
    private final GameService gameService;
    private final DomainWebMapper mapper;

    @ExceptionHandler(GameNotFoundException.class)
    public ResponseEntity<String> handleNotFound(GameNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(InvalidMoveException.class)
    public ResponseEntity<String> handleBadRequest(InvalidMoveException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    public WebController(GameService gameService, DomainWebMapper mapper) {
        this.gameService = gameService;
        this.mapper = mapper;
    }

    @PostMapping("/new")
    public GameWeb newGame(){
        return mapper.toWeb(gameService.newGame());
    }

    @GetMapping("/{uuid}")
    public GameWeb getGame(@PathVariable UUID uuid){
        return mapper.toWeb(gameService.getByUUID(uuid));
    }

    @PostMapping("/{uuid}")
    public GameWeb postGame(@PathVariable UUID uuid, @RequestBody GameWeb request){
        Game game = mapper.toDomain(request);

        if (!game.getUuid().equals(uuid)) {
            throw new GameNotFoundException("UUID in URL and request body do not match");
        }

        Game result = gameService.makeMove(game);

        return mapper.toWeb(result);
    }



}
