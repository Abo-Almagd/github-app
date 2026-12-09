package com.example.todo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createAndListTodo() throws Exception {
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Learn GitHub Actions\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn GitHub Actions"))
                .andExpect(jsonPath("$.done").value(false));

        mockMvc.perform(get("/api/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Learn GitHub Actions"));
    }

    @Test
    void toggleReturns404WhenMissing() throws Exception {
        mockMvc.perform(put("/api/todos/9999/toggle"))
                .andExpect(status().isNotFound());
    }
}
