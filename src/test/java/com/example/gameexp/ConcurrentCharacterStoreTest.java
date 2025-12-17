package com.example.gameexp;

import com.example.gameexp.domain.CharacterState;
import com.example.gameexp.domain.LevelUpTable;
import com.example.gameexp.service.CharacterStore;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConcurrentCharacterStoreTest {

    @Test
    void atomicUpdates() throws Exception {
        CharacterStore store = new CharacterStore(
                new LevelUpTable(new TreeMap<>(Map.of(
                        1, 100,
                        10, 110,
                        30, 0
                )))
        );

        ExecutorService ex = Executors.newFixedThreadPool(100);
        CyclicBarrier barrier = new CyclicBarrier(100);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            futures.add(ex.submit(() -> {
                barrier.await();
                store.addExp(1, 10);
                return null;
            }));
        }

        for (Future<?> f : futures) f.get();
        ex.shutdown();
        ex.awaitTermination(5, TimeUnit.SECONDS);

        CharacterState state = store.get(1);
        assertEquals(10, state.level());
        assertEquals(100, state.exp());
    }
}