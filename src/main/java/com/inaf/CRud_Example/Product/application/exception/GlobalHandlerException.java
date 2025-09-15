package com.inaf.CRud_Example.Product.application.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

@ControllerAdvice

public class GlobalHandlerException {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ResponseError> handleNotFoundException(ProductNotFoundException exception){
        ResponseError error = new ResponseError();
        error.setDate(LocalDate.now());
        error.setMessage((exception.getMessage()));
        error.setCause(HttpStatus.NOT_FOUND.toString());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
