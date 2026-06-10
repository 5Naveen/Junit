package infotech.test_application.globalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppHAndler {

    @ExceptionHandler(exception = Exception.class)
    public ResponseEntity<String> handleEx(Exception e){

        String message=e.getMessage();
        return new ResponseEntity<>("Exception Occured", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
