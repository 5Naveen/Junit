package infotech.test_application.service;

import org.springframework.stereotype.Service;

@Service
public class CalService {

    private int sum(int a,int b){
        return a+b;
    }

    public static boolean isEven(int Number){
        return Number%2==0;

    }
}
