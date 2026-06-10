package infotech.test_application.controller;

import infotech.test_application.entity.Customer;
import infotech.test_application.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {
    @Autowired
    private CustomerService customerService;
    @PostMapping("/customer")
    public ResponseEntity<String>saveCustomer(@RequestBody Customer customer){
        boolean isSaved = customerService.saveCustomer(customer);
        if (isSaved){
            return new ResponseEntity<>("SavedCustomer", HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>("Customer Not Saved",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
