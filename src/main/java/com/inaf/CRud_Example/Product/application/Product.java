package com.inaf.CRud_Example.Product.application;

import com.inaf.CRud_Example.Customer.application.Customer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PRODUIT")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "price")
    private Double prix;

    @ManyToOne
    @JoinColumn(name ="customer_id")
    private Customer customer;


}
