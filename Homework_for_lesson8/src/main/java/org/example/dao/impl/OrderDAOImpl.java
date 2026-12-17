package org.example.dao.impl;

import org.example.dao.DbConnection;
import org.example.dao.OrderDAO;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    private CustomerDAOImpl customerDAOImpl = new CustomerDAOImpl();
    private ProductDAOImpl productDAOImpl = new ProductDAOImpl();

    @Override
    public void addOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders (id, customer_id, product_id, quantity) VALUES (?, ?, ?, ?)";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, order.getId());
            preparedStatement.setString(2, order.getCustomer().getId());
            preparedStatement.setString(3, order.getProduct().getId());
            preparedStatement.setInt(4, order.getQuantity());

            preparedStatement.executeUpdate();
        }
    }

    @Override
    public Order findById(String id) throws SQLException {
        String sql = "SELECT * FROM orders WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return createOrder(resultSet);
                }
            }
        }

        return null;
    }

    @Override
    public List<Order> findAll() throws SQLException {
        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders ORDER BY id ASC";

        try (Connection connection = DbConnection.open();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                orders.add(createOrder(resultSet));
            }
        }

        return orders;
    }

    @Override
    public boolean updateOrder(String oldId, Order order) throws SQLException {
        if (findById(oldId) == null) {
            throw new SQLException("Không tìm thấy đơn hàng!");
        }

        String sql = "UPDATE orders SET id = ?, customer_id = ?, product_id = ?, quantity = ? WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, order.getId());
            preparedStatement.setString(2, order.getCustomer().getId());
            preparedStatement.setString(3, order.getProduct().getId());
            preparedStatement.setInt(4, order.getQuantity());
            preparedStatement.setString(5, oldId);

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;
        }
    }

    @Override
    public boolean deleteOrder(String id) throws SQLException {
        String sql = "DELETE FROM orders WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;
        }
    }

    private Order createOrder(ResultSet resultSet) throws SQLException {
        String id = resultSet.getString("id");
        String customerId = resultSet.getString("customer_id");
        String productId = resultSet.getString("product_id");
        int quantity = resultSet.getInt("quantity");

        Customer customer = customerDAOImpl.findById(customerId);
        Product product = productDAOImpl.findById(productId);

        return new Order(id, customer, product, quantity);
    }
}
