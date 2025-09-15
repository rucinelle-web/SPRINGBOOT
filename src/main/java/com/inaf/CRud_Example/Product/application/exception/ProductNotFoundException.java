package com.inaf.CRud_Example.Product.application.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException( ) {
        super("ce produit n'existe pas");
    }
}
