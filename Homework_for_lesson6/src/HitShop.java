import java.util.Scanner;

public class HitShop {

    public static final Scanner sc = new Scanner(System.in);

    public static ProductService productService = new ProductServiceImpl();
    public static OrderService orderService = new OrderServiceImpl();

    public static void main(String[] args) {
        Product p1 = new GeneralProduct("P01", "Áo thun", 150000, 20);
        Product p2 = new GeneralProduct("P01", "Áo thun mới", 160000, 10);

        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode() == p2.hashCode());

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
                    }
                    break;
                case 2:
                    printOrders();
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
        System.out.print("Nhập mã đơn hàng: ");
        String orderId = sc.nextLine();

        System.out.println("=== Nhập thông tin khách hàng ===");
        System.out.print("Nhập mã khách hàng: ");
        String customerId = sc.nextLine();
        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String customerPhone = sc.nextLine();

        System.out.println("\n=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(sc.nextLine());

        System.out.println("=== Nhập thông tin sản phẩm ===");
        System.out.print("Nhập mã sản phẩm: ");
        String productId = sc.nextLine();
        if (productService.findById(productId) != null) {
            System.out.println("ID sản phẩm đã tồn tại!");
            return;
        }
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double productPrice = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập tồn kho: ");
        int productStock = Integer.parseInt(sc.nextLine());

        Product product;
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

        System.out.print("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());

        Customer customer = new Customer(customerId, customerName, customerPhone);
        Order order = new Order(orderId, customer, product, quantity);

        productService.addProduct(product);
        orderService.addOrder(order);
        System.out.println("Thêm đơn hàng thành công!");
    }

    private static void printOrders() {
        orderService.printOrders();
    }

    private static void deleteOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần xóa: ");
            String orderId = sc.nextLine();

            orderService.deleteOrder(orderId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateOrder() {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String orderId = sc.nextLine();

            orderService.updateOrder(orderId);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void checkExpensive() {
        try {
            System.out.print("Nhập ID sản phẩm: ");
            String id = sc.nextLine();

            Product findProduct = productService.findById(id);

            if (findProduct.isExpensive()) {
                System.out.println("Sản phẩm " + findProduct.getName() + " đắt");
            } else {
                System.out.println("Sản phẩm " + findProduct.getName() + " không đắt");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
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
