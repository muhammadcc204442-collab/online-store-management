package com.ecommerce.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // GET all products
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // ADD product
    @PostMapping
    public Product add(@RequestBody Product product) {
        return repo.save(product);
    }

    // DELETE product
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}