package com.example.gameexp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CharacterControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void addExpWorks() throws Exception {
        mockMvc.perform(post("/api/v1/characters/1/exp")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"exp\":150}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.level").value(2))
                .andExpect(jsonPath("$.exp").value(50));
    }

    @Test
    void invalidIdReturns400() throws Exception {
        mockMvc.perform(post("/api/v1/characters/0/exp")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"exp\":10}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }
}