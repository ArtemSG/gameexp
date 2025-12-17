package com.example.gameexp;

import com.example.gameexp.config.LevelUpProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(LevelUpProperties.class)
public class GameExpApplication {
	public static void main(String[] args) {
		SpringApplication.run(GameExpApplication.class, args);
	}

}
