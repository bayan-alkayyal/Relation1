package com.example.Relation.Repository;

import com.example.Relation.Model.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile,Integer> {

    CustomerProfile findCustomerProfileById(Integer id);
}
