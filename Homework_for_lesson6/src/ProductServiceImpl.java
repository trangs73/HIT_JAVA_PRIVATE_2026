import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    public static List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ.");
        }

        products.add(product);
        System.out.println("Thêm sản phẩm thành công.");
    }

    @Override
    public Product findById(String id) {
        if (id == null) {
            throw new IllegalArgumentException("ID sản phẩm không hợp lệ.");
        }
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }

        return null;
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }
}
