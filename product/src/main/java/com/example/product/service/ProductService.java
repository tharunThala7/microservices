package com.example.product.service;

import com.example.product.model.Product;

import java.util.List;

public interface ProductService {
    
    Product createProduct(Product product);


    List<Product> getProducts();

    Product getProductById(Integer productId);

    List<Product> updateProduct(List<Product> product);
}
