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

@SpringBootTest(properties = {"Movielist.csv=classpath:multiple.csv", "spring.datasource.url=jdbc:h2:mem:multiple"})
@AutoConfigureMockMvc
public class AwardControllerMultipleProducersTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnMultipleProducers() throws Exception {
        String expectedResponse = """
                {
                    "min": [
                        {
                            "producer": "Producer B",
                            "interval": 2,
                            "previousWin": 2000,
                            "followingWin": 2002
                        }
                    ],
                    "max": [
                        {
                            "producer": "Producer A",
                            "interval": 5,
                            "previousWin": 2000,
                            "followingWin": 2005
                        },
                        {
                            "producer": "Producer C",
                            "interval": 5,
                            "previousWin": 2000,
                            "followingWin": 2005
                        }
                    ]
                }
                """;

        mockMvc.perform(get("/producers/award-intervals")).andExpect(status().isOk()).andExpect(content().json(expectedResponse, JsonCompareMode.LENIENT));
    }

}
