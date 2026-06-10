package infotech.test_application.controller;

import infotech.test_application.service.MsgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {
    @Autowired
    private MsgService msgService;
    @GetMapping("/welcome")
    public String Messaage(){
       String welcomeMsg=msgService.greet();
       String formattedMsg=null;
       if(welcomeMsg!=null){
           formattedMsg=welcomeMsg.toUpperCase();
       }
       return  formattedMsg;

    }
}
