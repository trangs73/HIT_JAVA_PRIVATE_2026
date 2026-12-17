package org.example.service;

import org.example.dto.CustomerDTO;
import org.example.dto.OrderDTO;
import org.example.dto.ProductDTO;
import org.example.model.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderService {
    void addOrder(OrderDTO orderDTO) throws SQLException;
    List<Order> getOrders() throws SQLException;
    void updateOrderId(String id, String newId) throws SQLException;
    void updateOrderCustomer(String id, CustomerDTO customerDTO) throws SQLException;
    void updateOrderProduct(String id, ProductDTO productDTO) throws SQLException;
    void updateOrderQuantity(String id, int quantity) throws SQLException;
    void deleteOrder(String id) throws SQLException;
}
