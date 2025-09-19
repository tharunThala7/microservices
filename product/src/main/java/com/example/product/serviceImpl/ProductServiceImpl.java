package com.example.product.serviceImpl;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import com.example.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Integer userId) {
        return productRepository.findById(userId).orElse
                (
                        Product.builder()
                                .name("not found")
                                .build()

                );
    }

    @Override
    public List<Product> updateProduct(List<Product> product) {

        List<Product> updatedProduct = new ArrayList<>();

        for (Product p : product) {
            Product existing = productRepository.findById(p.getId())
                    .orElseThrow(() -> new RuntimeException("product not found"));

            if (p.getName() != null) {
                existing.setName(p.getName());
            }
            if (p.getQuantity() != null) {
                existing.setQuantity(p.getQuantity());
            }

            if (p.getPrice() != null) {
                existing.setPrice(p.getPrice());
            }
            Product updated =  productRepository.save(p);
            updatedProduct.add(updated);

        }
        return updatedProduct;
    }
}
