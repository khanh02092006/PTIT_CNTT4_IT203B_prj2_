package database;


import entity.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {

    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    // thêm sản phẩm
    public void addProduct(Product product) {
        products.add(product);
    }

    // lấy danh sách sản phẩm
    public List<Product> getAllProducts() {
        return products;
    }

    // xoá sản phẩm theo id
    public boolean deleteProduct(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                products.remove(p);
                return true;
            }
        }
        return false;
    }

    // tìm sản phẩm theo id
    public Product findProductById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // cập nhật sản phẩm
    public boolean updateProduct(String id, Product newProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, newProduct);
                return true;
            }
        }
        return false;
    }
}
