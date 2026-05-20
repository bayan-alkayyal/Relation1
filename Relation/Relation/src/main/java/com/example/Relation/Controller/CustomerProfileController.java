package com.example.Relation.Controller;

import com.example.Relation.Api.ApiResponse;
import com.example.Relation.Model.CustomerProfile;
import com.example.Relation.Service.CustomerProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer-profile")
@RequiredArgsConstructor
public class CustomerProfileController {

    private final CustomerProfileService customerProfileService ;


    @GetMapping("/get")
    public ResponseEntity<?> getCustomerProfile(){
        return ResponseEntity.status(200).body(customerProfileService.getCustomerProfile());
    }

    @PostMapping("/create/{customerId}")
    public ResponseEntity<?> createProfile(@PathVariable Integer customerId, @RequestBody @Valid CustomerProfile customerProfile){
        customerProfileService.createProfile(customerId,customerProfile);
        return ResponseEntity.status(200).body(new ApiResponse("created profile successfully"));
    }

}
