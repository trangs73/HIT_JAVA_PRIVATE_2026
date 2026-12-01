import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    public static List<Order> orders = new ArrayList<>();
    public static final Scanner sc = new Scanner(System.in);

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order không hợp lệ.");
        }

        orders.add(order);
        System.out.println("Thêm order thành công.");
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách order trống.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) {
        Order orderUpdate = null;

        for (Order order : orders) {
            if (order.getId().equals(id)) {
                orderUpdate = order;
                break;
            }
        }

        if (orderUpdate == null) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
        }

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

                if (customerId.isEmpty() || customerName.isEmpty() || customerPhone.isEmpty()) {
                    throw new IllegalArgumentException("Thông tin khách hàng không hợp lệ.");
                }

                Customer customer = new Customer(customerId, customerName, customerPhone);

                orderUpdate.setCustomer(customer);
                break;

            case 3:
                System.out.println("=== Nhập thông tin sản phẩm ===");
                System.out.print("Nhập mã sản phẩm: ");
                String productId = sc.nextLine();
                System.out.print("Nhập tên sản phẩm: ");
                String productName = sc.nextLine();
                System.out.print("Nhập giá sản phẩm: ");
                double productPrice = Double.parseDouble(sc.nextLine());
                System.out.print("Nhập tồn kho: ");
                int productStock = Integer.parseInt(sc.nextLine());

                if (productId.isEmpty() || productName.isEmpty() ||
                    productPrice <= 0 || productStock < 0) {
                    throw new IllegalArgumentException("Thông tin sản phẩm không hợp lệ.");
                }

                Product product = new GeneralProduct(productId, productName, productPrice, productStock);
                orderUpdate.setProduct(product);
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
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }

        System.out.println("Sửa đơn hàng thành công!");
    }

    @Override
    public void deleteOrder(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) {
                orders.remove(order);
                System.out.println("Xóa đơn hàng thành công!");
                return;
            }
        }

        throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
    }

}
