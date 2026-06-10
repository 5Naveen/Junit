package infotech.test_application.controller;

import infotech.test_application.service.MsgService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers= MsgRestController.class)
public class TestMsgRestController {
    @MockitoBean
    private MsgService msgService;
    @Autowired
    private MockMvc mockMvc;
//    @Test
    public void testWelcomeMsg() throws Exception {

        when(msgService.greet()).thenReturn("Dummy data");
        MockHttpServletRequestBuilder req = MockMvcRequestBuilders.get("/welcome");
        MvcResult result=mockMvc.perform(req).andReturn();
        MockHttpServletResponse response=result.getResponse();
        int actualStatus=response.getStatus();
        Assertions.assertEquals(200,actualStatus);
    }


//    @Test
    public void testWelcomeMsg1() throws Exception {
        when(msgService.greet()).thenReturn(null);
        MockHttpServletRequestBuilder req = MockMvcRequestBuilders.get("/welcome");
        MvcResult result=mockMvc.perform(req).andReturn();
        MockHttpServletResponse response=result.getResponse();
        int ActualStatus=response.getStatus();
        Assertions.assertEquals(200,ActualStatus);


    }
    @Test
    public void testWelcomeMsg3() throws Exception {
        when(msgService.greet()).thenThrow(RuntimeException.class);
        MockHttpServletRequestBuilder req=MockMvcRequestBuilders.get("/welcome");

        try{
            mockMvc.perform(req)
                    .andExpect(status().isInternalServerError())
                    .andExpect(content().string("Exception Occured"));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
