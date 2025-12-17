package com.example.gameexp;

import com.example.gameexp.domain.CharacterState;
import com.example.gameexp.domain.LevelUpTable;
import com.example.gameexp.service.CharacterStore;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CharacterStoreTest {
    @Test
    void multiLevelUp() {
        CharacterStore store = new CharacterStore(
                new LevelUpTable(new TreeMap<>(Map.of(
                        1, 100,
                        10, 110,
                        30, 0
                )))
        );

        CharacterState state = store.addExp(1, 250);
        assertEquals(3, state.level());
        assertEquals(50, state.exp());
    }
}
