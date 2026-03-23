

import database.ProductDatabase;
import entity.Product;
import factory.ProductFactory;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {

            System.out.println("\n---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("----------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addProduct(sc, db);
                    break;

                case 2:
                    showProducts(db);
                    break;

                case 3:
                    updateProduct(sc, db);
                    break;

                case 4:
                    deleteProduct(sc, db);
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addProduct(Scanner sc, ProductDatabase db) {

        System.out.println("Chọn loại sản phẩm:");
        System.out.println("1. Physical Product");
        System.out.println("2. Digital Product");

        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá: ");
        double price = sc.nextDouble();

        double extra;

        if (type == 1) {
            System.out.print("Nhập weight: ");
        } else {
            System.out.print("Nhập size (MB): ");
        }

        extra = sc.nextDouble();

        Product product = ProductFactory.createProduct(type, id, name, price, extra);

        db.addProduct(product);

        System.out.println("Thêm sản phẩm thành công!");
    }

    // xem danh sách sản phẩm
    private static void showProducts(ProductDatabase db) {

        List<Product> list = db.getAllProducts();

        if (list.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }

        for (Product p : list) {
            p.displayInfo();
            System.out.println("--------------------");
        }
    }

    // cập nhật sản phẩm
    private static void updateProduct(Scanner sc, ProductDatabase db) {

        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
        String id = sc.nextLine();

        Product oldProduct = db.findProductById(id);

        if (oldProduct == null) {
            System.out.println("Không tìm thấy sản phẩm!");
            return;
        }

        System.out.println("Nhập thông tin mới:");

        System.out.print("Tên mới: ");
        String name = sc.nextLine();

        System.out.print("Giá mới: ");
        double price = sc.nextDouble();

        System.out.print("Thông số mới (weight/size): ");
        double extra = sc.nextDouble();

        Product newProduct;

        if (oldProduct.getClass().getSimpleName().equals("PhysicalProduct")) {
            newProduct = ProductFactory.createProduct(1, id, name, price, extra);
        } else {
            newProduct = ProductFactory.createProduct(2, id, name, price, extra);
        }

        db.updateProduct(id, newProduct);

        System.out.println("Cập nhật thành công!");
    }

    // xoá sản phẩm
    private static void deleteProduct(Scanner sc, ProductDatabase db) {

        System.out.print("Nhập ID sản phẩm cần xoá: ");
        String id = sc.nextLine();

        boolean result = db.deleteProduct(id);

        if (result) {
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Không tìm thấy sản phẩm!");
        }
    }
}