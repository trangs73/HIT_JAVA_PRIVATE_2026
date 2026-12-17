package org.example.service.impl;

import org.example.dao.CustomerDAO;
import org.example.dao.OrderDAO;
import org.example.dao.ProductDAO;
import org.example.dao.impl.CustomerDAOImpl;
import org.example.dao.impl.OrderDAOImpl;
import org.example.dao.impl.ProductDAOImpl;
import org.example.dto.CustomerDTO;
import org.example.dto.OrderDTO;
import org.example.dto.ProductDTO;
import org.example.model.*;
import org.example.service.OrderService;

import java.sql.SQLException;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final CustomerDAO customerDAO = new CustomerDAOImpl();
    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    public void addOrder(OrderDTO orderDTO) throws SQLException {
        if (orderDTO == null) {
            throw new IllegalArgumentException("Đơn hàng không hợp lệ.");
        }

        if (orderDTO.getId() != null && !orderDTO.getId().isBlank()
                && orderDAO.findById(orderDTO.getId()) != null) {
            throw new IllegalArgumentException("Mã đơn hàng đã tồn tại.");
        }

        CustomerDTO customerDTO = orderDTO.getCustomer();
        if (customerDTO == null) {
            throw new IllegalArgumentException("Khách hàng không hợp lệ.");
        }

        Customer customer = customerDAO.findById(customerDTO.getId());
        boolean isNewCustomer = (customer == null);
        if (isNewCustomer) {
            customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getPhone());
        }

        ProductDTO productDTO = orderDTO.getProduct();
        if (productDTO == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ.");
        }

        Product product = productDAO.findById(productDTO.getId());
        boolean isNewProduct = (product == null);
        if (isNewProduct) {
            if ("GENERAL".equals(productDTO.getType())) {
                product = new GeneralProduct(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock());
            } else if ("BOOK".equals(productDTO.getType())) {
                product = new Book(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock(), productDTO.getAuthor());
            } else if ("CAKE".equals(productDTO.getType())) {
                product = new Cake(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock(), productDTO.getBrand());
            } else {
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
            }
        }

        Order order = new Order(orderDTO.getId(), customer, product, orderDTO.getQuantity());

        if (isNewCustomer) {
            customerDAO.addCustomer(customer);
        }
        if (isNewProduct) {
            productDAO.addProduct(product);
        }

        orderDAO.addOrder(order);
    }

    @Override
    public List<Order> getOrders() throws SQLException {
        return orderDAO.findAll();
    }

    @Override
    public void updateOrderId(String id, String newId) throws SQLException {
        Order order = findOrderOrThrow(id);

        if (newId != null && !newId.isBlank() && orderDAO.findById(newId) != null) {
            throw new IllegalArgumentException("Mã đơn hàng đã tồn tại.");
        }

        order.setId(newId);

        if (!orderDAO.updateOrder(id, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void updateOrderCustomer(String id, CustomerDTO customerDTO) throws SQLException {
        Order order = findOrderOrThrow(id);
        if (customerDTO == null) {
            throw new IllegalArgumentException("Khách hàng không hợp lệ.");
        }

        Customer customer = customerDAO.findById(customerDTO.getId());
        boolean isNewCustomer = (customer == null);
        if (isNewCustomer) {
            customer = new Customer(customerDTO.getId(), customerDTO.getName(), customerDTO.getPhone());
        }
        order.setCustomer(customer);

        if (isNewCustomer) {
            customerDAO.addCustomer(customer);
        }

        if (!orderDAO.updateOrder(id, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void updateOrderProduct(String id, ProductDTO productDTO) throws SQLException {
        Order order = findOrderOrThrow(id);
        if (productDTO == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ.");
        }

        Product product = productDAO.findById(productDTO.getId());
        boolean isNewProduct = (product == null);
        if (isNewProduct) {
            if ("GENERAL".equals(productDTO.getType())) {
                product = new GeneralProduct(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock());
            } else if ("BOOK".equals(productDTO.getType())) {
                product = new Book(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock(), productDTO.getAuthor());
            } else if ("CAKE".equals(productDTO.getType())) {
                product = new Cake(productDTO.getId(), productDTO.getName(), productDTO.getPrice(), productDTO.getStock(), productDTO.getBrand());
            } else {
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
            }
        }
        order.setProduct(product);

        if (isNewProduct) {
            productDAO.addProduct(product);
        }

        if (!orderDAO.updateOrder(id, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void updateOrderQuantity(String id, int quantity) throws SQLException {
        Order order = findOrderOrThrow(id);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        order.setQuantity(quantity);

        if (!orderDAO.updateOrder(id, order)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        if (!orderDAO.deleteOrder(id)) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
    }

    private Order findOrderOrThrow(String id) throws SQLException {
        Order order = orderDAO.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }
        return order;
    }
}
