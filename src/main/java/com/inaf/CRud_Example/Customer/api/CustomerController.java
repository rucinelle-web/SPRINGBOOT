package com.inaf.CRud_Example.Customer.api;

import com.inaf.CRud_Example.Customer.api.dto.CustomerRequestDto;
import com.inaf.CRud_Example.Customer.api.dto.CustomerResponseDto;
import com.inaf.CRud_Example.Customer.domain.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/custumer")
public class CustomerController {
    private  final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/save")
    public ResponseEntity<CustomerResponseDto> createCustomer(@RequestBody CustomerRequestDto customerRequestDto){
        return ResponseEntity.ok(customerService.createCustomer(customerRequestDto));

    }
    @GetMapping("/list")
    public  ResponseEntity<List<CustomerResponseDto>> getCustomer(){
        return  ResponseEntity.ok(
                customerService.getCustomer()
        );
    }
    @PutMapping("/update/{id}")
    public  ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable("id") int id,
            @RequestBody CustomerRequestDto customerRequestDto
    ){
        return  ResponseEntity.ok(customerService.updateCustomer(id,customerRequestDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteCustomer(@PathVariable("id") int id){
        return ResponseEntity.ok(customerService.deleteCustomer(id));
    }
}
