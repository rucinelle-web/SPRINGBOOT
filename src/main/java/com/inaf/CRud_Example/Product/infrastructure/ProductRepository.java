package com.inaf.CRud_Example.Product.infrastructure;

import com.inaf.CRud_Example.Product.application.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
