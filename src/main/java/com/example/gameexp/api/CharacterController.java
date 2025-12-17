package com.example.gameexp.api;

import com.example.gameexp.domain.CharacterState;
import com.example.gameexp.dto.AddExpRequest;
import com.example.gameexp.service.CharacterStore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/v1/characters")
public class CharacterController {

    private final CharacterStore store;

    public CharacterController(CharacterStore store) {
        this.store = store;
    }

    @PostMapping("/{id}/exp")
    public CharacterState addExp(
            @PathVariable @Min(1) int id,
            @RequestBody @Valid AddExpRequest req) {
        log.debug("HTTP POST /characters/{}/exp exp={}", id, req.exp());
        return store.addExp(id, req.exp());
    }

    @GetMapping("/{id}")
    public CharacterState get(@PathVariable @Min(1) int id) {
        return store.get(id);
    }
}