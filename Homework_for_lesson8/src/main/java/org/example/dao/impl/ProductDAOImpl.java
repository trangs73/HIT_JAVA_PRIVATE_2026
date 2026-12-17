package org.example.dao.impl;

import org.example.dao.DbConnection;
import org.example.dao.ProductDAO;
import org.example.model.Book;
import org.example.model.Cake;
import org.example.model.GeneralProduct;
import org.example.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (id, name, price, stock, type, author, brand) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, product.getId());
            preparedStatement.setString(2, product.getName());
            preparedStatement.setDouble(3, product.getPrice());
            preparedStatement.setInt(4, product.getStock());

            if (product instanceof Book) {
                Book book = (Book) product;

                preparedStatement.setString(5, "BOOK");
                preparedStatement.setString(6, book.getAuthor());
                preparedStatement.setNull(7, Types.VARCHAR);
            } else if (product instanceof Cake) {
                Cake cake = (Cake) product;

                preparedStatement.setString(5, "CAKE");
                preparedStatement.setNull(6, Types.VARCHAR);
                preparedStatement.setString(7, cake.getBrand());
            } else {
                preparedStatement.setString(5, "GENERAL");
                preparedStatement.setNull(6, Types.VARCHAR);
                preparedStatement.setNull(7, Types.VARCHAR);
            }

            preparedStatement.executeUpdate();
        }
    }

    @Override
    public Product findById(String id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return createProduct(resultSet);
                }
            }
        }

        return null;
    }

    @Override
    public List<Product> findAll() throws SQLException {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products ORDER BY id ASC";

        try (Connection connection = DbConnection.open();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                products.add(createProduct(resultSet));
            }
        }

        return products;
    }

    private Product createProduct(ResultSet resultSet) throws SQLException {
        String id = resultSet.getString("id");
        String name = resultSet.getString("name");
        double price = resultSet.getDouble("price");
        int stock = resultSet.getInt("stock");
        String type = resultSet.getString("type");

        if ("BOOK".equals(type)) {
            String author = resultSet.getString("author");
            return new Book(id, name, price, stock, author);
        } else if ("CAKE".equals(type)) {
            String brand = resultSet.getString("brand");
            return new Cake(id, name, price, stock, brand);
        } else {
            return new GeneralProduct(id, name, price, stock);
        }
    }
}

