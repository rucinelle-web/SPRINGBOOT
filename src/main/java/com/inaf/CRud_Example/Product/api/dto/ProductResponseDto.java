package com.inaf.CRud_Example.Product.api.dto;

public record ProductResponseDto(
        Integer id,
        String nom,
        Double prix
) {

}
