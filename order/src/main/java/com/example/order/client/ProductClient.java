package com.example.order.client;

import com.example.order.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "product")
public interface ProductClient {

    @GetMapping("/get-product-by-id/{productId}")
     ResponseEntity<Product> getProductById(@PathVariable Integer productId);

    @PutMapping("/update-product/{productId}")
     ResponseEntity<Product> updateProduct(@RequestBody Product product, @PathVariable("productId") Integer productId);


}
