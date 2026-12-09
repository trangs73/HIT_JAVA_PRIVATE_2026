package org.example;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private OrderDAO orderDAO = new OrderDAO();
    public static final Scanner sc = new Scanner(System.in);

    @Override
    public void addOrder(Order order) throws SQLException {
        if (order == null) {
            throw new IllegalArgumentException("Order không hợp lệ.");
        }

        orderDAO.addOrder(order);
        System.out.println("Thêm order thành công.");
    }

    @Override
    public void printOrders() throws SQLException {
        List<Order> orders = orderDAO.findAll();
        if (orders.isEmpty()) {
            System.out.println("Danh sách order trống.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) throws SQLException {
        Order orderUpdate = orderDAO.findById(id);

        if (orderUpdate == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng!");
        }

        HitShop.updateOrderDetails(orderUpdate);

        orderDAO.updateOrder(id, orderUpdate);

        System.out.println("Sửa đơn hàng thành công!");
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        orderDAO.deleteOrder(id);
        System.out.println("Xoá đơn hàng thành công!");
    }

}
