package io.github.kaikycruz.full_stack_test_back.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AwardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnMinAndMaxIntervalsFromDefaultCsv() throws Exception {
        String expectedResponse = """
                {
                    "min": [
                        {
                            "producer": "Joel Silver",
                            "interval": 1,
                            "previousWin": 1990,
                            "followingWin": 1991
                        }
                    ],
                    "max": [
                        {
                            "producer": "Matthew Vaughn",
                            "interval": 13,
                            "previousWin": 2002,
                            "followingWin": 2015
                        }
                    ]
                }
                """;

        mockMvc.perform(get("/producers/award-intervals"))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedResponse, JsonCompareMode.STRICT));
    }
}
