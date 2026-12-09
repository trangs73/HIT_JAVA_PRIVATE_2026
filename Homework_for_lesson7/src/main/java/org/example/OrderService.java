package org.example;

import java.sql.SQLException;

public interface OrderService {
    void addOrder(Order order) throws SQLException;
    void printOrders() throws SQLException;
    void updateOrder(String id) throws SQLException;
    void deleteOrder(String id) throws SQLException;
}
