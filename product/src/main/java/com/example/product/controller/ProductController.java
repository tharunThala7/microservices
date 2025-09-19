package com.example.product.controller;


import com.example.product.model.Product;
import com.example.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    @PostMapping("/create-product")
    public ResponseEntity<Product> addUser(@RequestBody Product user){
        Product product  = productService.createProduct(user);
        return ResponseEntity.ok(product);

    }

    @GetMapping("/get-all-products")
    public ResponseEntity<List<Product>> getProducts(){
        List<Product> products  = productService.getProducts();
        return ResponseEntity.ok(products);

    }

    @GetMapping("/get-product-by-id/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer productId){
        Product product  = productService.getProductById(productId);
        return ResponseEntity.ok(product);

    }

    @PutMapping("/update-product/{productId}")
    public ResponseEntity<List<Product>> updateProduct(@RequestBody List<Product> product,@PathVariable("productId") Integer productId){
        List<Product> updatedProduct  = productService.updateProduct(product);
        return ResponseEntity.ok(product);

    }
}

