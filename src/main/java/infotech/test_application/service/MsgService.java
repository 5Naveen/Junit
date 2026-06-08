package infotech.test_application.service;

import org.springframework.stereotype.Service;

@Service
public class MsgService {
    public String greet() {
        String msg = "Welcome to Infotech";
        return msg;
    }
    public String honey(){
        String msg="Good Morning";
        return msg;
    }
}
