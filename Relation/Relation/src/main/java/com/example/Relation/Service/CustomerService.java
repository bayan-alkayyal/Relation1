package com.example.Relation.Service;

import com.example.Relation.Api.ApiException;
import com.example.Relation.Model.Customer;
import com.example.Relation.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> getCustomer(){
       return customerRepository.findAll();
    }


    public void addCustomer(Customer customer){
        customerRepository.save(customer);
    }

    public void updateCustomer(Integer customerId , Customer customer){

        Customer oldCustomer = customerRepository.findCustomerById(customerId);

        if(oldCustomer == null){
            throw new ApiException("Customer not found");
        }

        oldCustomer.setUserName(customer.getUserName());
        oldCustomer.setPassword(customer.getPassword());
        oldCustomer.setEmail(customer.getEmail());

        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer customerId){

        Customer customer = customerRepository.findCustomerById(customerId);

        if(customer == null){
            throw new ApiException("Customer not found");
        }

        customerRepository.delete(customer);
    }


}
