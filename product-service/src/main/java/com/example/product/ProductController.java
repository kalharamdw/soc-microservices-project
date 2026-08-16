package com.example.product;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*") // Allows the UI to fetch data without CORS blocks
public class ProductController {

    private final ProductRepository repository;

    // Inject the MongoDB repository
    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // Fetch all products from the database
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Fetch a single product by its MongoDB ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) {
        // Returns the product if found, or null if it doesn't exist
        return repository.findById(id).orElse(null);
    }

    // Save a new product to the database
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repository.save(product);
    }
}