package com.example.Relation.Controller;


import com.example.Relation.Api.ApiResponse;
import com.example.Relation.Model.Customer;
import com.example.Relation.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService ;

    @GetMapping("/get")
    public ResponseEntity<?> getCustomer(){
        return ResponseEntity.status(200).body(customerService.getCustomer());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addCustomer(@RequestBody @Valid Customer customer){

        customerService.addCustomer(customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer added successfully"));
    }

    @PutMapping("/update/{customerId}")
    public ResponseEntity<?> addCustomer(Integer customerId , @RequestBody @Valid Customer customer){

        customerService.updateCustomer(customerId, customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer updated successfully"));
    }

    @DeleteMapping("delete/{customerId}")
    public ResponseEntity<?> deleteCustomer(Integer customerId){

        customerService.deleteCustomer(customerId);
        return ResponseEntity.status(200).body(new ApiResponse("Customer deleted successfully"));
    }





}
