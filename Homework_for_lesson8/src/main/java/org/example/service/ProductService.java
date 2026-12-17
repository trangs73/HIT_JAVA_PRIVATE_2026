package org.example.service;

import org.example.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {
    Product findById(String id) throws SQLException;
    List<Product> getProducts() throws SQLException;
}
