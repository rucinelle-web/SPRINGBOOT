package com.inaf.CRud_Example.Customer.domain.service;

import com.inaf.CRud_Example.Customer.api.dto.CustomerRequestDto;
import com.inaf.CRud_Example.Customer.api.dto.CustomerResponseDto;

import java.util.List;

public interface CustomerService {
    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto);

    public List<CustomerResponseDto>  getCustomer();

    public  CustomerResponseDto updateCustomer(int id,CustomerRequestDto customerRequestDto);

    public  Boolean deleteCustomer(int id);
}
