package edu.icet.service;

import edu.icet.Gender;
import edu.icet.model.Customer;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    ArrayList<String> customerNameList = new ArrayList<>();
    ArrayList<Customer> customerArrayList = new ArrayList<>();
    public ArrayList<String> getName(){
        return customerNameList;
    }
    public void addCustomerName(String name) {
        customerNameList.add(name);
    }
    public List<Customer> getAll(){
        return customerArrayList;
    }

    public void addCustomer(Customer customer) {
        customerArrayList.add(customer);
    }
}