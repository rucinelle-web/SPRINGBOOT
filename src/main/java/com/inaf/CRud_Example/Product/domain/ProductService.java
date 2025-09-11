package com.inaf.CRud_Example.Product.domain;

import com.inaf.CRud_Example.Product.application.Product;
import com.inaf.CRud_Example.Product.infrastructure.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Product createProduct(Product product){
        Product product1 = productRepository.save(
                new Product(null,product.getNom(),product.getPrix())
        );
        return new Product(product1.getId(),product1.getNom(),product1.getPrix());

    }
    public List<Product> listProduct(){
        List<Product> productList = new ArrayList<>();
        productRepository.findAll().forEach((element)->

                productList.add(new Product(element.getId(),element.getNom(),element.getPrix())));
        return productList;
    }
    public  Product updateProduct(int id,Product product){
        Optional<Product> findProduct = productRepository.findById(id);
        if(findProduct.isPresent()){
            Product product1 =findProduct.get();
            product1.setNom(product.getNom());
            product.setPrix(product.getPrix());
            Product updated = productRepository.save(product1);
            return  new Product(updated.getId(),updated.getNom(),updated.getPrix());
        }
        return null;
    }
    public  Boolean deleteProduct(int id){
        Optional<Product> find = productRepository.findById(id);
        if(find.isPresent()){
            productRepository.delete(find.get());
            return true;
        }
        return  false;
    }



}
