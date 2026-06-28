package com.example.datasource.storage;

import com.example.datasource.model.BoardEntity;
import com.example.datasource.model.GameEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DataStorage {
    private final ConcurrentHashMap<UUID, GameEntity> map = new ConcurrentHashMap<>();

    public GameEntity get(UUID uuid){
        return map.get(uuid);
    }

    public void save(UUID uuid, GameEntity gameEntity){
        map.put(uuid, gameEntity);
    }
}
