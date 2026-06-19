package in.guvi.practicesession.controller;

import in.guvi.practicesession.dto.CalcRequestDto;
import in.guvi.practicesession.service.CalcService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CalcController.class) // acts as a postman for rest controller for testing
public class CalcControllerTests {

    @Autowired
    private MockMvc mockMvc; // Making rest api call

    @MockitoBean
    private CalcService calcService; // creating calcService bean manually

    @Autowired
    private ObjectMapper objectMapper; // Object to JSON conversion

    @Test
    void testAddApi() throws Exception {
        CalcRequestDto requestDto = new CalcRequestDto(4.0, 5.0);

        when(calcService.add(4.0, 5.0))
                .thenReturn(9.0);

        mockMvc.perform(
                post("/calc/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(content().string("9.0"));
    }
}
