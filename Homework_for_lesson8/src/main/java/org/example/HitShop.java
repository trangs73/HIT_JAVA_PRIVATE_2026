package org.example;

import org.example.controller.OrderController;
import org.example.controller.PaymentController;
import org.example.controller.ProductController;
import org.example.dto.CustomerDTO;
import org.example.dto.OrderDTO;
import org.example.dto.ProductDTO;
import org.example.model.*;
import org.example.service.*;
import java.util.Scanner;

public class HitShop {

    public static final Scanner sc = new Scanner(System.in);
    public static OrderController orderController = new OrderController();
    public static ProductController productController = new ProductController();
    public static PaymentController paymentController = new PaymentController();

    public static void main(String[] args) {

        while (true) {
            System.out.println();
            System.out.println("===== HITSHOP - QUẢN LÝ ĐƠN HÀNG =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Xem danh sách đơn hàng");
            System.out.println("3. Sửa đơn hàng theo ID");
            System.out.println("4. Xóa đơn hàng theo ID");
            System.out.println("5. Kiểm tra sản phẩm có đắt không");
            System.out.println("6. Thanh toán đơn hàng");
            System.out.println("0. Thoát");

            int choice;
            System.out.print("Chọn chức năng: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
                continue;
            }

            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    System.out.println(orderController.getOrderList());
                    break;
                case 3:
                    updateOrder();
                    break;
                case 4:
                    deleteOrder();
                    break;
                case 5:
                    checkExpensive();
                    break;
                case 6:
                    payment();
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Chức năng không hợp lệ");
            }
        }
    }


    private static void addOrder() {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine();

            CustomerDTO customerDTO = inputCustomerDTO();
            ProductDTO productDTO = inputProductDTO();

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine());

            OrderDTO orderDTO = new OrderDTO(orderId, customerDTO, productDTO, quantity);
            System.out.println(orderController.addOrder(orderDTO));
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu số không hợp lệ!");
        }
    }

    private static void updateOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String orderId = sc.nextLine();

            System.out.println("=== Chọn thông tin cần sửa ===");
            System.out.println("1. Sửa ID đơn hàng");
            System.out.println("2. Sửa Customer");
            System.out.println("3. Sửa Product");
            System.out.println("4. Sửa số lượng mua");
            System.out.print("Nhập lựa chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập ID mới: ");
                    String newId = sc.nextLine();
                    System.out.println(orderController.updateOrderId(orderId, newId));
                    break;
                case 2:
                    CustomerDTO customerDTO = inputCustomerDTO();
                    System.out.println(orderController.updateOrderCustomer(orderId, customerDTO));
                    break;
                case 3:
                    ProductDTO productDTO = inputProductDTO();
                    System.out.println(orderController.updateOrderProduct(orderId, productDTO));
                    break;
                case 4:
                    System.out.print("Nhập số lượng mua mới: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    System.out.println(orderController.updateOrderQuantity(orderId, quantity));
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu số không hợp lệ!");
        }
    }

    private static void deleteOrder() {
        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String orderId = sc.nextLine();

        System.out.println(orderController.deleteOrder(orderId));
    }

    private static void checkExpensive() {
        System.out.print("Nhập ID sản phẩm: ");
        String id = sc.nextLine();

        System.out.println(productController.checkExpensive(id));
    }

    private static void payment() {
        try {
            System.out.print("Nhập ID đơn hàng cần thanh toán: ");
            String orderId = sc.nextLine();

            System.out.println("1. Thanh toán qua Momo");
            System.out.println("2. Thanh toán qua HITBank");
            System.out.print("Chọn hình thức thanh toán: ");
            int choice = Integer.parseInt(sc.nextLine());

            System.out.println(paymentController.pay(orderId, choice));
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu số không hợp lệ!");
        }
    }

    private static CustomerDTO inputCustomerDTO() {
        System.out.println("=== Nhập thông tin khách hàng ===");
        System.out.print("Nhập mã khách hàng: ");
        String customerId = sc.nextLine();
        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String customerPhone = sc.nextLine();
        return new CustomerDTO(customerId, customerName, customerPhone);
    }

    private static ProductDTO inputProductDTO() {
        System.out.println("=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn: ");
        int typeChoice = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã sản phẩm: ");
        String productId = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double productPrice = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập tồn kho: ");
        int productStock = Integer.parseInt(sc.nextLine());

        String type;
        String author = null;
        String brand = null;
        if (typeChoice == 1) {
            type = "GENERAL";
        } else if (typeChoice == 2) {
            type = "BOOK";
            System.out.print("Nhập tên tác giả: ");
            author = sc.nextLine();
        } else if (typeChoice == 3) {
            type = "CAKE";
            System.out.print("Nhập thương hiệu bánh: ");
            brand = sc.nextLine();
        } else {
            type = "INVALID";
        }
        return new ProductDTO(type, productId, productName, productPrice, productStock, author, brand);
    }
}
