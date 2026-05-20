package com.example.Relation.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "customer_profile" )
public class CustomerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id ;

    @NotEmpty(message = "phone can not be empty")
    @Column(nullable = false , unique = true)
    private String phone ;

    @NotEmpty(message = "address can not be empty")
    @Column(nullable = false)
    private String address ;


    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
