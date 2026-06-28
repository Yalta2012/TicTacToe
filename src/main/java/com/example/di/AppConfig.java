package com.example.di;

import com.example.datasource.mapper.DomainDataSourceMapper;
import com.example.datasource.repository.GameRepository;
import com.example.datasource.service.GameService;
import com.example.datasource.storage.DataStorage;
import com.example.web.controller.WebController;
import com.example.web.mapper.DomainWebMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public DataStorage dataStorage() {
        return new DataStorage();
    }

    @Bean
    public DomainDataSourceMapper domainDataSourceMapper() {
        return new DomainDataSourceMapper();
    }

    @Bean
    public DomainWebMapper domainWebMapper() {
        return new DomainWebMapper();
    }

    @Bean
    public GameRepository gameRepository(DataStorage storage) {
        return new GameRepository(storage);
    }

    @Bean
    public GameService gameService(GameRepository repository, DomainDataSourceMapper dsMapper) {
        return new GameService(repository, dsMapper);
    }

    @Bean
    public WebController webController(GameService service, DomainWebMapper webMapper) {
        return new WebController(service, webMapper);
    }
}
