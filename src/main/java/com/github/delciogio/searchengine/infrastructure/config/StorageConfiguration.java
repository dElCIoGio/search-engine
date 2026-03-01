package com.github.delciogio.searchengine.infrastructure.config;

import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.infrastructure.storage.MemoryStorage;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfiguration {

    @Bean("memoryStorage")
    public Storage memoryStorage() {
        return new MemoryStorage();
    }
}
