package com.example.Relation.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @NotEmpty(message = "User name must not be empty")
    @Column(nullable = false)
    private String userName ;

    @NotEmpty(message = "Password must not be empty")
    @Column(nullable = false)
    private String password ;

    @Email
    @Column(columnDefinition = "varchar(100)" , nullable = false , unique = true)
    private String email ;

    @OneToOne(mappedBy = "customer" , cascade = CascadeType.ALL)
    @JsonIgnore
    private CustomerProfile customerProfile ;

}
