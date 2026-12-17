package org.example.service.impl;

import org.example.dao.ProductDAO;
import org.example.dao.impl.ProductDAOImpl;
import org.example.model.Product;
import org.example.service.ProductService;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    public Product findById(String id) throws SQLException {
        Product product = productDAO.findById(id);

        if (product == null) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm!");
        }

        return product;
    }

    @Override
    public List<Product> getProducts() throws SQLException {
        return productDAO.findAll();
    }
}
