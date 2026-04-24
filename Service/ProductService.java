package com.ws101.Tan.EcommerceApi.Service;

import com.ws101.Tan.EcommerceApi.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
 * In-memory storage implementation for ProductService.
 * This service can use a List<Product> instead of database.
 * IDs are generated using a counter like (idCounter)
 * to make sure uniqueness across all operations.
 */

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    private Long idCounter = 11L;

    public ProductService() {
        products.add(new Product(1L, "Laptop", "Gaming laptop", 75000, "Electronics", 10, null));
        products.add(new Product(2L, "Phone", "Smartphone", 30000, "Electronics", 20, null));
        products.add(new Product(3L, "Headphones", "Wireless headphones", 5000, "Accessories", 15, null));
        products.add(new Product(4L, "Keyboard", "Mechanical keyboard", 3500, "Accessories", 25, null));
        products.add(new Product(5L, "Mouse", "Gaming mouse", 1500, "Accessories", 30, null));
        products.add(new Product(6L, "Monitor", "24 inch monitor", 12000, "Electronics", 8, null));
        products.add(new Product(7L, "Chair", "Office chair", 8000, "Furniture", 12, null));
        products.add(new Product(8L, "Table", "Wooden table", 6000, "Furniture", 5, null));
        products.add(new Product(9L, "Shoes", "Running shoes", 2500, "Fashion", 40, null));
        products.add(new Product(10L, "Watch", "Smart watch", 7000, "Fashion", 18, null));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Product createProduct(Product product) {
        product.setId(idCounter++);
        products.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);

        if (existing != null) {
            existing.setName(updatedProduct.getName());
            existing.setDescription(updatedProduct.getDescription());
            existing.setPrice(updatedProduct.getPrice());
            existing.setCategory(updatedProduct.getCategory());
            existing.setStockQuantity(updatedProduct.getStockQuantity());
            existing.setImageUrl(updatedProduct.getImageUrl());
        }

        return existing;
    }

    public boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> filterByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> filterByPrice(double min, double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    public List<Product> searchByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}