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

@SpringBootTest(properties = {"Movielist.csv=classpath:no-repeat.csv", "spring.datasource.url=jdbc:h2:mem:no-repeat"})
@AutoConfigureMockMvc
public class AwardControllerNoRepeatTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnNoRepeatWinner() throws Exception {
        String expectedResponse = """
                {
                    "min": [],
                    "max": []
                }
                """;

        mockMvc.perform(get("/producers/award-intervals")).andExpect(status().isOk()).andExpect(content().json(expectedResponse, JsonCompareMode.LENIENT));
    }
}
