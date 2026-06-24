package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    // Khởi tạo List chứa sẵn 3 sản phẩm giả lập
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Điện thoại iPhone 15 Pro", 25000000.0));
        products.add(new Product(2L, "Laptop MacBook Air M3", 28000000.0));
        products.add(new Product(3L, "Tai nghe AirPods Pro 2", 6000000.0));
    }

    // Hàm trả về danh sách sản phẩm
    public List<Product> getAllProducts() {
        return products;
    }
}