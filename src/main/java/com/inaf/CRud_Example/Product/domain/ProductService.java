package com.inaf.CRud_Example.Product.domain;

import com.inaf.CRud_Example.Customer.application.Customer;
import com.inaf.CRud_Example.Customer.infrastructure.CustomerRepository;
import com.inaf.CRud_Example.Product.api.dto.ProductRequestDto;
import com.inaf.CRud_Example.Product.api.dto.ProductResponseDto;
import com.inaf.CRud_Example.Product.application.Product;
import com.inaf.CRud_Example.Product.application.exception.ProductNotFoundException;
import com.inaf.CRud_Example.Product.infrastructure.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private  final CustomerRepository customerRepository;

    public ProductService(ProductRepository productRepository, CustomerRepository customerRepository) {
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto){
        Optional<Customer> foundCustomer = customerRepository.findById(productRequestDto.customerId());
        if(foundCustomer.isPresent()){
            Product product1 = productRepository.save(
                    new Product(null,productRequestDto.nom(),productRequestDto.prix(),foundCustomer.get())
            );
            return new ProductResponseDto(product1.getId(),product1.getNom(),product1.getPrix());

        }
        throw  new ProductNotFoundException();
        }


    public List<ProductResponseDto> listProduct(){
        List<ProductResponseDto> productList = new ArrayList<>();
        productRepository.findAll().forEach((element)->

                productList.add(new ProductResponseDto(element.getId(),element.getNom(),element.getPrix())));
        return productList;
    }
    public ProductResponseDto updateProduct(int id,ProductRequestDto productRequestDto){
        Optional<Product> findProduct = productRepository.findById(id);
        Optional<Customer> foundCustomer = customerRepository.findById(productRequestDto.customerId());
        if(findProduct.isPresent() &&  foundCustomer.isPresent()){
            Product product1 =findProduct.get();
            product1.setNom(productRequestDto.nom());
            product1.setPrix(productRequestDto.prix());
            product1.setCustomer(foundCustomer.get());

            Product updated = productRepository.save(product1);
            return  new ProductResponseDto(updated.getId(),updated.getNom(),updated.getPrix());
        }
      throw  new ProductNotFoundException();
    }
    public  Boolean deleteProduct(int id){
        Optional<Product> find = productRepository.findById(id);
        if(find.isPresent()){
            productRepository.delete(find.get());
            return true;
        }
        throw  new ProductNotFoundException();
    }



}
