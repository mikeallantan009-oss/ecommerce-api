package com.ws101.Tan.EcommerceApi.Service;

package com.ws101.tan.service;

import com.ws101.Tan.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
/*
 * In-Memory Data Storage Approach:
 * This service uses a List<Product> to store product data in memory.
 * No database is used. Data will be lost when the application stops.
 * This approach is used for learning purposes only.
 */
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private long nextId = 11;

    // Constructor with sample data (10 products)
    public ProductService() {
        products.add(new Product(1L, "Laptop", "Gaming laptop", 55000, "Electronics", 10, null));
        products.add(new Product(2L, "Phone", "Smartphone", 25000, "Electronics", 20, null));
        products.add(new Product(3L, "Headphones", "Wireless headphones", 3000, "Accessories", 50, null));
        products.add(new Product(4L, "Shoes", "Running shoes", 4000, "Fashion", 15, null));
        products.add(new Product(5L, "Watch", "Smart watch", 8000, "Accessories", 25, null));
        products.add(new Product(6L, "Backpack", "Travel backpack", 1500, "Fashion", 30, null));
        products.add(new Product(7L, "Tablet", "Android tablet", 18000, "Electronics", 12, null));
        products.add(new Product(8L, "Keyboard", "Mechanical keyboard", 2500, "Accessories", 40, null));
        products.add(new Product(9L, "Monitor", "24-inch monitor", 9000, "Electronics", 18, null));
        products.add(new Product(10L, "Mouse", "Wireless mouse", 1200, "Accessories", 60, null));
    }

    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }

    // Find product by ID
    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Create product (auto ID generation)
    public Product addProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    // Update product
    public Product updateProduct(Long id, Product updatedProduct) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.setName(updatedProduct.getName());
                p.setDescription(updatedProduct.getDescription());
                p.setPrice(updatedProduct.getPrice());
                p.setCategory(updatedProduct.getCategory());
                p.setStockQuantity(updatedProduct.getStockQuantity());
                p.setImageUrl(updatedProduct.getImageUrl());
                return p;
            }
        }
        return null;
    }

    // Delete product
    public boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }

    // Filter by category
    public List<Product> getByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Filter by price range
    public List<Product> getByPriceRange(double min, double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    // Search by name
    public List<Product> searchByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}