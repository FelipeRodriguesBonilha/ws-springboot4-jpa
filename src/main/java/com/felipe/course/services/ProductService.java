package com.felipe.course.services;

import com.felipe.course.entities.Product;
import com.felipe.course.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findByid(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.get();
    }
}
