package com.inaf.CRud_Example.Customer.domain.serviceImpl;

import com.inaf.CRud_Example.Customer.api.dto.CustomerRequestDto;
import com.inaf.CRud_Example.Customer.api.dto.CustomerResponseDto;
import com.inaf.CRud_Example.Customer.application.Customer;
import com.inaf.CRud_Example.Customer.domain.service.CustomerService;
import com.inaf.CRud_Example.Customer.infrastructure.CustomerRepository;
import com.inaf.CRud_Example.Product.application.Product;
import com.inaf.CRud_Example.Product.infrastructure.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional

public class CustumerServiceImpl implements CustomerService {
    private  final CustomerRepository customerRepository;
    private  final ProductRepository productRepository;

    public CustumerServiceImpl(CustomerRepository customerRepository, ProductRepository productRepository) {
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @Override
    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto) {
       List<Product> productList = productRepository.findAllById(customerRequestDto.ProductIds());
            Customer customer = customerRepository.save(
                    new Customer(null, customerRequestDto.name(), customerRequestDto.addresse(), productList)
            );
            return new CustomerResponseDto(customer.getId(), customerRequestDto.name(), customerRequestDto.addresse(),customer.getProductList());

    }

    @Override
    public List<CustomerResponseDto> getCustomer() {
        List<CustomerResponseDto> list = new ArrayList<>();
        customerRepository.findAll().forEach((element)->{
            list.add(new CustomerResponseDto(element.getId(),element.getName(),element.getAddresse(),element.getProductList()));
        });

        return list;
    }

    @Override
    public CustomerResponseDto updateCustomer(int id, CustomerRequestDto customerRequestDto) {
        Optional<Customer> foundCustomer = customerRepository.findById(id);
        List<Product> productList = productRepository.findAllById(customerRequestDto.ProductIds());
        if(foundCustomer.isPresent() && !productList.isEmpty()){
            Customer customer = foundCustomer.get();
            customer.setName(customerRequestDto.name());
            customer.setAddresse(customerRequestDto.addresse());
            customer.setProductList(productList);
             var updated = customerRepository.save(customer);
             return new CustomerResponseDto(updated.getId(), updated.getName(), updated.getAddresse(),updated.getProductList() );
        }
        return  null;
    }

    @Override
    public Boolean deleteCustomer(int id) {
        Optional<Customer> foundCustomer = customerRepository.findById(id);
        if(foundCustomer.isPresent()){
            customerRepository.delete(foundCustomer.get());
            return  true;
        }
        return  false;
    }
}
