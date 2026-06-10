package infotech.test_application.controller;

import infotech.test_application.entity.Customer;
import infotech.test_application.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.osgi.annotation.versioning.Version;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(controllers = CustomerRestController.class)
public class CustomerRestControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private CustomerService customerService;

    @Test
    public void TestToSaveCustomer() throws Exception {
        Customer c=new Customer();
        c.setId(1);
        c.setName("Naveen");
        c.setEmail("naveen@gmail.com");

        when(customerService.saveCustomer(any(Customer.class))).thenReturn(true);

        ObjectMapper objectMapper=new ObjectMapper();
        String customerJson=objectMapper.writeValueAsString(c);


        MockHttpServletRequestBuilder req= MockMvcRequestBuilders.post("/customer").contentType("application/json")
                        .content(customerJson);

        mockMvc.perform(req)
                .andExpect(status().isCreated())
                .andExpect(content().string("SavedCustomer"));

    }
}
