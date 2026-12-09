package org.example;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    private CustomerDAO customerDAO = new CustomerDAO();
    private ProductDAO productDAO = new ProductDAO();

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

    public void updateOrder(String oldId, Order order) throws SQLException {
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

            preparedStatement.executeUpdate();
        }
    }

    public void deleteOrder(String id) throws SQLException {
        String sql = "DELETE FROM orders WHERE id = ?";

        try (Connection connection = DbConnection.open();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, id);

            preparedStatement.executeUpdate();
        }
    }

    private Order createOrder(ResultSet resultSet) throws SQLException {
        String id = resultSet.getString("id");
        String customerId = resultSet.getString("customer_id");
        String productId = resultSet.getString("product_id");
        int quantity = resultSet.getInt("quantity");

        Customer customer = customerDAO.findById(customerId);
        Product product = productDAO.findById(productId);

        return new Order(id, customer, product, quantity);
    }
}
