package com.inaf.CRud_Example.Product.api;

import com.inaf.CRud_Example.Product.application.Product;
import com.inaf.CRud_Example.Product.domain.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/save")
    public ResponseEntity<Product> create(@RequestBody Product product){
        return ResponseEntity.ok(
                productService.createProduct(product)
        );
    }
    @GetMapping("")
    public ResponseEntity<List<Product>> listProduct(){
        return ResponseEntity.ok(
               productService.listProduct()
        );

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Integer id,
            @RequestBody Product product
    ){
        return  ResponseEntity.ok(
                productService.updateProduct(id,product)
        );
    }
    @DeleteMapping("delete/{id}")
    public  ResponseEntity<Boolean> delete (@PathVariable("id")int id){
        return  ResponseEntity.ok(
                productService.deleteProduct(id)
        );
    }
}
