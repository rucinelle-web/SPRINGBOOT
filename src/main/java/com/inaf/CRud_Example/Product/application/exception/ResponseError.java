package com.inaf.CRud_Example.Product.application.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ResponseError {
    private LocalDate date;
    private String cause;
    private  String message;
}
