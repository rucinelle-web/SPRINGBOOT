package com.inaf.CRud_Example.Customer.api.dto;

import com.inaf.CRud_Example.Product.application.Product;

import java.util.List;

public record CustomerResponseDto(
        Integer id,
        String name,
        String address,
        List<Product> productList
) {
}
