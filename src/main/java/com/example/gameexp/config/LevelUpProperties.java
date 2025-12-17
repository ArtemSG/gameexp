package com.example.gameexp.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.NavigableMap;
import java.util.TreeMap;

@Setter
@Getter
@ConfigurationProperties(prefix = "level-up")
public class LevelUpProperties {
    // TreeMap is needed for sorted data and using the ceilingEntry() function.
    private NavigableMap<Integer, Integer> levels = new TreeMap<>();

}
