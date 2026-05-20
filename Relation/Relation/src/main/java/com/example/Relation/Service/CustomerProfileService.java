package com.example.Relation.Service;

import com.example.Relation.Api.ApiException;
import com.example.Relation.Model.Customer;
import com.example.Relation.Model.CustomerProfile;
import com.example.Relation.Repository.CustomerProfileRepository;
import com.example.Relation.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CustomerProfileService {

    private final CustomerProfileRepository customerProfileRepository ;
    private final CustomerRepository customerRepository;


    public List<CustomerProfile> getCustomerProfile(){
        return customerProfileRepository.findAll();
    }

    public void  createProfile(Integer customerId , CustomerProfile customerProfile){

        Customer customer = customerRepository.findCustomerById(customerId);

        if(customer == null){
            throw new ApiException("Customer not found");
        }

        customerProfile.setCustomer(customer);

        customerProfileRepository.save(customerProfile);

    }


}
