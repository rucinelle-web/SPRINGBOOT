package com.inaf.CRud_Example.Customer.application;

import com.inaf.CRud_Example.Product.application.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="CUSTOMER")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
     private  String name;

    @Column(name = "address")
    private  String addresse;
     @OneToMany(mappedBy = "customer")
    private List<Product> ProductList;



}
