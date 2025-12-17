package com.example.gameexp.config;

import com.example.gameexp.domain.LevelUpTable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LevelUpConfiguration {

    @Bean
    LevelUpTable levelUpTable(LevelUpProperties props) {
        return new LevelUpTable(props.getLevels());
    }
}
