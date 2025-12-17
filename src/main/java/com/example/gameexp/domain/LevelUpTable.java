package com.example.gameexp.domain;

import java.util.NavigableMap;
import java.util.TreeMap;

public final class LevelUpTable {
    private final NavigableMap<Integer, Integer> table;
    private final int maxLevel;

    public LevelUpTable(NavigableMap<Integer, Integer> table) {
        this.table = new TreeMap<>(table);
        this.maxLevel = this.table.lastKey();
        validate();
    }

    private void validate() {
        if (!table.containsKey(CharacterState.START_LEVEL))
            throw new IllegalStateException("Missing start level");

        for (var e : table.entrySet()) {
            if (e.getKey() <= 0)
                throw new IllegalStateException("Invalid level " + e.getKey());
            if (e.getValue() <= 0 && e.getKey() != maxLevel)
                throw new IllegalStateException("Invalid exp for level " + e.getKey());
        }
    }

    public boolean isMaxLevel(int level) {
        return level >= maxLevel;
    }

    public int expToNextLevel(int level) {
        if (isMaxLevel(level)) return Integer.MAX_VALUE;
        // floorEntry due to "breaking points"
        var entry = table.floorEntry(level);
        if (entry == null) throw new IllegalStateException("No level-up info for level " + level);
        return entry.getValue();
    }
}
