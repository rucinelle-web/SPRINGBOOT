package com.inaf.CRud_Example.Customer.api.dto;

import java.util.List;

public record CustomerRequestDto(

        String name,
        String addresse,
        List<Integer> ProductIds



) {
}
