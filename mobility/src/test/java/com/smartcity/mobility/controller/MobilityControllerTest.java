package com.smartcity.mobility.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class MobilityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetAllLines() throws Exception {
        mockMvc.perform(get("/api/mobility/lines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].lineNumber").value("L1"));
    }

    @Test
    void testGetLineByNumber() throws Exception {
        mockMvc.perform(get("/api/mobility/lines/L1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("BUS"));
    }
}