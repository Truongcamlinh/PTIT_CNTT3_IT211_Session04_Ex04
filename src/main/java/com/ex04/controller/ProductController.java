package com.ex04.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1500.0, 10));
        products.add(new Product("P002", "Mouse", 25.0, 50));
    }

    static class Product {
        private String productId;
        private String productName;
        private double price;
        private int quantity;

        public Product() {
        }

        public Product(String productId, String productName, double price, int quantity) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product request
    ) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                product.setProductName(request.getProductName());
                product.setPrice(request.getPrice());
                product.setQuantity(request.getQuantity());

                return ResponseEntity.ok(product);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Product with id " + productId + " not found");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                products.remove(product);

                return ResponseEntity.ok("Product with id " + productId + " deleted successfully");
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Product with id " + productId + " not found");
    }
}