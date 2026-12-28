package com.example.inventory.service;

import com.example.inventory.dto.ProductRequest;
import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(ProductRequest request) {
        Product product = new Product(
                request.name().trim(),
                request.description() != null ? request.description().trim() : null,
                request.price(),
                request.quantity(),
                request.category().trim(),
                request.active() != null ? request.active() : true
        );
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found with id: " + id));
    }

    public List<Product> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category.trim());
    }

    public Product update(Long id, ProductRequest request) {
        Product existing = getById(id);
        existing.setName(request.name().trim());
        existing.setDescription(request.description() != null ? request.description().trim() : null);
        existing.setPrice(request.price());
        existing.setQuantity(request.quantity());
        existing.setCategory(request.category().trim());
        existing.setActive(request.active() != null ? request.active() : existing.getActive());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Product existing = getById(id);
        repository.delete(existing);
    }
}
