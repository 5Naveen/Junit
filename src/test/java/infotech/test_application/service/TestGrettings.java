package infotech.test_application.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestGrettings {
    @Autowired
    private MsgService msgService;
    @Test
    public void WelcomeMsg(){
        String welcomeMsg=msgService.greet();
        Assertions.assertEquals("Welcome to Infotech",welcomeMsg);
    }

}
