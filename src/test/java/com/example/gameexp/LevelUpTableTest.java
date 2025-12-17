package com.example.gameexp;

import com.example.gameexp.domain.LevelUpTable;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

class LevelUpTableTest {
    @Test
    void usesNextGreaterLevel() {
        LevelUpTable t = new LevelUpTable(new TreeMap<>(Map.of(1, 100, 10, 110, 30, 0)));
        assertEquals(100, t.expToNextLevel(2));
    }

    @Test
    void stopsAtMaxLevel() {
        LevelUpTable t = new LevelUpTable(new TreeMap<>(Map.of(1, 100, 10, 110, 30, 0)));
        assertTrue(t.isMaxLevel(30));
    }
}
