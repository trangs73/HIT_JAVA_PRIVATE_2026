package org.example;

import java.sql.SQLException;
import java.util.Scanner;

public class HitShop {

    public static final Scanner sc = new Scanner(System.in);
    public static CustomerDAO customerDAO = new CustomerDAO();
    public static ProductDAO productDAO = new ProductDAO();
    public static ProductService productService = new ProductServiceImpl();
    public static OrderService orderService = new OrderServiceImpl();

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
                    try {
                        addOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (SQLException e) {
                        System.out.println("Lỗi khi thêm đơn hàng: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        printOrders();
                    } catch (SQLException e) {
                        System.out.println("Lỗi khi đọc danh sách đơn hàng: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        updateOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (SQLException e) {
                        System.out.println("Lỗi khi sửa đơn hàng: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        deleteOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (SQLException e) {
                        System.out.println("Lỗi khi xóa đơn hàng: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        checkExpensive();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (SQLException e) {
                        System.out.println("Lỗi khi tìm sản phẩm: " + e.getMessage());
                    }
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


    private static void addOrder() throws SQLException {
        System.out.print("Nhập mã đơn hàng: ");
        String orderId = sc.nextLine();

        System.out.println("=== Nhập thông tin khách hàng ===");
        System.out.print("Nhập mã khách hàng: ");
        String customerId = sc.nextLine();
        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String customerPhone = sc.nextLine();

        Customer customer = customerDAO.findById(customerId);

        if (customer != null) {
            System.out.println("Khách hàng đã tồn tại. Sử dụng dữ liệu đã lưu.");
        } else {
            customer = new Customer(customerId, customerName, customerPhone);
        }

        System.out.println("\n=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(sc.nextLine());

        System.out.println("=== Nhập thông tin sản phẩm ===");
        System.out.print("Nhập mã sản phẩm: ");
        String productId = sc.nextLine();
        Product product = productDAO.findById(productId);

        if (product != null) {
            System.out.println("Sản phẩm đã tồn tại. Sử dụng dữ liệu đã lưu.");
        } else {

            System.out.print("Nhập tên sản phẩm: ");
            String productName = sc.nextLine();

            System.out.print("Nhập giá sản phẩm: ");
            double productPrice = Double.parseDouble(sc.nextLine());

            System.out.print("Nhập tồn kho: ");
            int productStock = Integer.parseInt(sc.nextLine());

            if (type == 1) {
                product = new GeneralProduct(
                        productId, productName, productPrice, productStock);

            } else if (type == 2) {
                System.out.print("Nhập tên tác giả: ");
                String author = sc.nextLine();

                product = new Book(
                        productId, productName, productPrice, productStock, author);

            } else if (type == 3) {
                System.out.print("Nhập thương hiệu bánh: ");
                String brand = sc.nextLine();

                product = new Cake(
                        productId, productName, productPrice, productStock, brand);

            } else {
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
            }
        }

        System.out.print("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());

        Order order = new Order(orderId, customer, product, quantity);

        if (customerDAO.findById(customerId) == null) {
            customerDAO.addCustomer(customer);
        }

        if (productDAO.findById(productId) == null) {
            productService.addProduct(product);
        }

        orderService.addOrder(order);
        System.out.println("Thêm đơn hàng thành công!");
    }

    private static void printOrders() throws SQLException {
        orderService.printOrders();
    }

    private static void deleteOrder() throws SQLException {
        try {
            System.out.print("Nhập mã đơn hàng cần xóa: ");
            String orderId = sc.nextLine();

            orderService.deleteOrder(orderId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateOrder() throws SQLException {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String orderId = sc.nextLine();

            orderService.updateOrder(orderId);
    }

    static void updateOrderDetails(Order orderUpdate) throws SQLException {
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

                if (newId.isEmpty()) {
                    throw new IllegalArgumentException("ID đơn hàng không được trống.");
                }

                orderUpdate.setId(newId);
                break;

            case 2:
                System.out.println("=== Nhập thông tin khách hàng ===");
                System.out.print("Nhập mã khách hàng: ");
                String customerId = sc.nextLine();
                System.out.print("Nhập tên khách hàng: ");
                String customerName = sc.nextLine();
                System.out.print("Nhập số điện thoại: ");
                String customerPhone = sc.nextLine();

                Customer customer = customerDAO.findById(customerId);

                if (customer != null) {
                    System.out.println("Khách hàng đã tồn tại. Sử dụng dữ liệu đã lưu.");
                } else {
                    customer = new Customer(customerId, customerName, customerPhone);
                }

                orderUpdate.setCustomer(customer);

                if (customerDAO.findById(customerId) == null) {
                    customerDAO.addCustomer(customer);
                }
                break;

            case 3:
                System.out.println("=== Chọn loại sản phẩm ===");
                System.out.println("1. Product - Sản phẩm thông thường");
                System.out.println("2. Book - Sách");
                System.out.println("3. Cake - Bánh");
                System.out.print("Lựa chọn: ");

                int type = Integer.parseInt(sc.nextLine());

                System.out.print("Nhập mã sản phẩm: ");
                String productId = sc.nextLine();

                Product product = productDAO.findById(productId);

                if (product != null) {
                    System.out.println("Sản phẩm đã tồn tại. Sử dụng dữ liệu đã lưu.");
                } else {

                    System.out.print("Nhập tên sản phẩm: ");
                    String productName = sc.nextLine();

                    System.out.print("Nhập giá sản phẩm: ");
                    double productPrice = Double.parseDouble(sc.nextLine());

                    System.out.print("Nhập tồn kho: ");
                    int productStock = Integer.parseInt(sc.nextLine());

                    if (type == 1) {
                        product = new GeneralProduct(productId, productName, productPrice, productStock);

                    } else if (type == 2) {
                        System.out.print("Nhập tên tác giả: ");
                        String author = sc.nextLine();

                        product = new Book(productId, productName, productPrice, productStock, author);

                    } else if (type == 3) {
                        System.out.print("Nhập thương hiệu bánh: ");
                        String brand = sc.nextLine();

                        product = new Cake(productId, productName, productPrice, productStock, brand);

                    } else {
                        throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
                    }
                }

                orderUpdate.setProduct(product);

                if (productDAO.findById(productId) == null) {
                    productService.addProduct(product);
                }
                break;

            case 4:
                System.out.print("Nhập số lượng mua mới: ");
                int quantity = Integer.parseInt(sc.nextLine());

                if (quantity <= 0) {
                    throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0");
                }

                orderUpdate.setQuantity(quantity);
                break;

            default:
                throw new IllegalArgumentException("Lựa chọn không hợp lệ!");
        }
    }

    private static void checkExpensive() throws SQLException {
        System.out.print("Nhập ID sản phẩm: ");
        String id = sc.nextLine();

        Product findProduct = productService.findById(id);

        if (findProduct.isExpensive()) {
            System.out.println("Sản phẩm " + findProduct.getName() + " đắt");
        } else {
            System.out.println("Sản phẩm " + findProduct.getName() + " không đắt");
        }
    }

    private static void payment() {
        System.out.print("Nhập ID đơn hàng cần thanh toán: ");
        String orderId = sc.nextLine();

        System.out.println("1. Thanh toán qua Momo");
        System.out.println("2. Thanh toán qua HITBank");
        System.out.print("Chọn hình thức thanh toán: ");
        int choice = Integer.parseInt(sc.nextLine());

        PaymentService paymentService;
        if (choice == 1) {
            paymentService = new MomoPaymentService();
        } else if (choice == 2) {
            paymentService= new BankPaymentService();
        } else {
            System.out.println("Hình thức thanh toán không hợp lệ.");
            return;
        }

        paymentService.pay(orderId);
    }
}
