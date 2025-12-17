package com.example.gameexp.service;

import com.example.gameexp.domain.CharacterState;
import com.example.gameexp.domain.LevelUpTable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
public class CharacterStore {
    private final ConcurrentHashMap<Integer, AtomicReference<CharacterState>> store = new ConcurrentHashMap<>();
    private final LevelUpTable table;

    public CharacterStore(LevelUpTable table) {
        this.table = table;
    }

    public CharacterState addExp(int id, int addExp) {
        log.debug("Add exp request: characterId={}, exp={}", id, addExp);
        if (id <= 0 || addExp <= 0) {
            log.warn("Invalid addExp request: id={}, exp={}", id, addExp);
            throw new IllegalArgumentException("Invalid input");
        }

        AtomicReference<CharacterState> ref =
                store.computeIfAbsent(id, k -> {
                    log.info("Creating new character id={}", id);
                    return new AtomicReference<>(CharacterState.initial());
                });

        return ref.updateAndGet(s -> {
            int level = s.level();
            int exp;

            try {
                exp = Math.addExact(s.exp(), addExp);
            } catch (ArithmeticException e) {
                log.error("EXP overflow for character {}", id, e);
                throw e;
            }

            while (!table.isMaxLevel(level)) {
                int need = table.expToNextLevel(level);
                if (exp < need) break;
                exp -= need;
                level++;
            }

            log.debug(
                    "Character {} updated: level {}->{} exp {}->{}",
                    id, s.level(), level, s.exp(), exp
            );

            return new CharacterState(level, exp);
        });
    }

    public CharacterState get(int id) {
        if (id <= 0) throw new IllegalArgumentException("Invalid id");
        store.putIfAbsent(id, new AtomicReference<>(CharacterState.initial()));

        return store.get(id).get();
    }
}
