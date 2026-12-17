package org.example.controller;

import org.example.model.Product;
import org.example.service.ProductService;
import org.example.service.impl.ProductServiceImpl;

import java.sql.SQLException;

public class ProductController {
    private ProductService productService = new ProductServiceImpl();

    public String checkExpensive(String productId) {
        try {
            Product product = productService.findById(productId);
            return product.isExpensive() ? "Sản phẩm đắt" : "Sản phẩm không đắt";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
}
