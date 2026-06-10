package infotech.test_application.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Method;

@SpringBootTest
public class CalServiceTest {
    @Test
    public void testPrivateMethod() throws Exception {
        CalService  cal=new CalService();
        Method method=CalService.class.getDeclaredMethod("sum", int.class, int.class);
        method.setAccessible(true);
        int result= (int) method.invoke(cal, 20, 50);
        Assertions.assertEquals(70,result);

    }
    @Test
    public void TestIsEven(){
        boolean even = CalService.isEven(20);
        Assertions.assertTrue(even);
    }

    @ParameterizedTest
    @ValueSource(ints={2,4,6,8,10})
    public void TestEven(int num){
        boolean even = CalService.isEven(num);
        Assertions.assertTrue(even);

    }

}
