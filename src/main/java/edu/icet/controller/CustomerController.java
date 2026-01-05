package edu.icet.controller;

import edu.icet.Gender;
import edu.icet.model.Customer;
import edu.icet.service.CustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@CrossOrigin
@Tag(name = "Customer Controller")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/name")
    @ResponseBody
    public List<String> getName() {
        return customerService.getName();

    }
    @PostMapping("/Add-Customer-name")
    @ResponseBody
    public void addCustomerName(@RequestBody String name){
        customerService.addCustomerName(name);
    }
    @GetMapping("/Get-customer")
    @ResponseBody
    public List<Customer> getAll(){
        return customerService.getAll();
    }
    @PostMapping("/Add-Customer")
    @ResponseBody
    public void addCustomer(@RequestBody Customer customer){
        customerService.addCustomer(customer);
    }

}
