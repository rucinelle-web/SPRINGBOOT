package com.inaf.CRud_Example.Product.api.dto;

public record ProductRequestDto(
        String nom,
        Double prix,
        Integer customerId
) {
}
