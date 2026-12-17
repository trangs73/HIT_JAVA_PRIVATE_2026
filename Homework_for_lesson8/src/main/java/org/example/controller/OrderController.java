package org.example.controller;

import org.example.dto.CustomerDTO;
import org.example.dto.OrderDTO;
import org.example.dto.ProductDTO;
import org.example.model.Order;
import org.example.service.OrderService;
import org.example.service.impl.OrderServiceImpl;

import java.sql.SQLException;
import java.util.List;

public class OrderController {
    private final OrderService orderService = new OrderServiceImpl();

    public String addOrder(OrderDTO orderDTO) {
        try {
            orderService.addOrder(orderDTO);
            return "Thêm đơn hàng thành công.";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sỏ dữ liệu: " + e.getMessage();
        }
    }

    public String getOrderList() {
        try {
            List<Order> orders = orderService.getOrders();
            if (orders.isEmpty()) {
                return "Danh sách đơn hàng trống!";
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < orders.size(); i++) {
                sb.append(orders.get(i));
                if (i < orders.size() - 1) {
                    sb.append(System.lineSeparator());
                }
            }
            return sb.toString();
        } catch (SQLException e) {
            return "Lỗi cơ sỏ dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderId(String id, String newId) {
        try {
            orderService.updateOrderId(id, newId);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sỏ dữ liệu: " + e.getMessage();
        }
    }

    public String updateOrderCustomer(String id, CustomerDTO customerDTO) {
        try {
            orderService.updateOrderCustomer(id, customerDTO);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
    public String updateOrderProduct(String id, ProductDTO productDTO) {
        try {
            orderService.updateOrderProduct(id, productDTO);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
    public String updateOrderQuantity(String id, int quantity) {
        try {
            orderService.updateOrderQuantity(id, quantity);
            return "Sửa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
    public String deleteOrder(String id) {
        try {
            orderService.deleteOrder(id);
            return "Xóa đơn hàng thành công!";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            return "Lỗi cơ sở dữ liệu: " + e.getMessage();
        }
    }
}
