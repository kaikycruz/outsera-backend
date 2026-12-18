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

@SpringBootTest(properties = {
        "Movielist.csv=classpath:ties.csv",
        "spring.datasource.url=jdbc:h2:mem:ties"
})
@AutoConfigureMockMvc
public class AwardControllerTiesTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnAllTiedProducersFromCsv() throws Exception {
        String expectedResponse = """
                {
                    "min": [
                        {
                            "producer": "Producer A",
                            "interval": 1,
                            "previousWin": 2000,
                            "followingWin": 2001
                        },
                        {
                            "producer": "Producer B",
                            "interval": 1,
                            "previousWin": 2002,
                            "followingWin": 2003
                        }
                    ],
                    "max": [
                        {
                            "producer": "Producer C",
                            "interval": 10,
                            "previousWin": 1980,
                            "followingWin": 1990
                        },
                        {
                            "producer": "Producer D",
                            "interval": 10,
                            "previousWin": 1981,
                            "followingWin": 1991
                        }
                    ]
                }
                """;

        mockMvc.perform(get("/producers/award-intervals"))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedResponse, JsonCompareMode.LENIENT));
    }
}
