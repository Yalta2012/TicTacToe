package com.example.datasource.repository;

import com.example.datasource.model.GameEntity;
import com.example.datasource.storage.DataStorage;

import java.util.Optional;
import java.util.UUID;

public class GameRepository {

    private final DataStorage storage;

    public GameRepository(DataStorage storage){
        this.storage = storage;
    }

    public Optional<GameEntity> getByUUID(UUID uuid){
        return Optional.ofNullable(storage.get(uuid));
    }

    public void save(GameEntity gameEntity){
        storage.save(gameEntity.getUuid(), gameEntity);
    }
}
