package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAO {

    public void addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customer (id, name, phone) VALUES (?, ?, ?)";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, customer.getId());
            preparedStatement.setString(2, customer.getName());
            preparedStatement.setString(3, customer.getPhone());

            preparedStatement.executeUpdate();
        }
    }

    public Customer findById(String id) throws SQLException {
        String sql = "SELECT * FROM customers WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String customerId = resultSet.getString("id");
                    String customerName = resultSet.getString("name");
                    String customerPhone = resultSet.getString("phone");

                    return new Customer(customerId, customerName, customerPhone);
                }
            }
        }

        return null;
    }
}
