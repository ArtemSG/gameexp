package com.example.gameexp.dto;

import jakarta.validation.constraints.Min;

public record AddExpRequest(@Min(1) int exp) {}
