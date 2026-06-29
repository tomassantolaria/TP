import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InventoryManager {

    private static List<Product> products = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadInitialData();

        int option = -1;

        while (option != 0) {
            System.out.println("==== INVENTORY MENU ====");
            System.out.println("1 - List products");
            System.out.println("2 - Add product");
            System.out.println("3 - Sell product");
            System.out.println("4 - Search product");
            System.out.println("5 - Show total value");
            System.out.println("0 - Exit");

            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                listProducts();
            } else if (option == 2) {
                addProduct();
            } else if (option == 3) {
                sellProduct();
            } else if (option == 4) {
                searchProduct();
            } else if (option == 5) {
                showTotalValue();
            } else if (option == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option");
            }
        }
    }

    private static void loadInitialData() {
        products.add(new Product(1, "Notebook", 1200.0, 10));
        products.add(new Product(2, "Mouse", 25.0, 50));
        products.add(new Product(3, "Keyboard", 45.0, 30));
        products.add(new Product(4, "Monitor", 300.0, 15));
        products.add(new Product(5, "USB Cable", 8.0, 100));
    }

    private static void listProducts() {
        System.out.println("Product list:");

        for (Product p : products) {
            System.out.println(
                    p.id + " - " + p.name + " - $" + p.price + " - Stock: " + p.stock);
        }
    }

    private static void addProduct() {
        System.out.println("Enter product id:");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter product name:");
        String name = scanner.nextLine();

        System.out.println("Enter product price:");
        double price = scanner.nextDouble();

        System.out.println("Enter product stock:");
        int stock = scanner.nextInt();

        Product existingProduct = findProductById(id);

        if (existingProduct != null) {
            System.out.println("Product already exists");
            return;
        }

        if (price < 0) {
            System.out.println("Invalid price");
        }

        if (stock < 0) {
            System.out.println("Invalid stock");
        }

        products.add(new Product(id, name, price, stock));
        System.out.println("Product added");
    }

    private static void sellProduct() {
        System.out.println("Enter product id:");
        int id = scanner.nextInt();

        System.out.println("Enter quantity:");
        int quantity = scanner.nextInt();

        Product product = findProductById(id);

        if (product == null) {
            System.out.println("Product not found");
        } else {
            if (quantity <= 0) {
                System.out.println("Invalid quantity");
            } else {
                if (product.stock >= quantity) {
                    product.stock = product.stock - quantity;
                    System.out.println("Sale completed");
                } else {
                    System.out.println("Not enough stock");
                }
            }
        }
    }

    private static void searchProduct() {
        System.out.println("Enter product name:");
        String name = scanner.nextLine();

        boolean found = false;

        for (Product p : products) {
            if (p.name.toLowerCase().contains(name.toLowerCase())) {
                System.out.println(
                        p.id + " - " + p.name + " - $" + p.price + " - Stock: " + p.stock);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No products found");
        }
    }

    private static Product findProductById(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    private static void showTotalValue() {
        double total = 0;

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            total = total + product.price * product.stock;
        }

        System.out.println("Total inventory value: $" + total);
    }

    static class Product {

        public int id;
        public String name;
        public double price;
        public int stock;

        public Product(int id, String name, double price, int stock) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }
    }
}
