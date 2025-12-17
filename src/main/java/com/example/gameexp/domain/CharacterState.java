package com.example.gameexp.domain;

public record CharacterState(int level, int exp) {
    public static final int START_LEVEL = 1;

    public static CharacterState initial() {
        return new CharacterState(START_LEVEL, 0);
    }
}
