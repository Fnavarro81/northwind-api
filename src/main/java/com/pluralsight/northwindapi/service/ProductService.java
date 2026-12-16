package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;
@Service

public class ProductService {
    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(@PathVariable Integer id) {
        return productRepository.findById(id);
    }
}
