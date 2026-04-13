import java.util.Scanner;

class Product {
    int productId;
    String productName;
    int quantity;
    double price;

    void addProduct(int id, String name, int qty, double pr) {
        productId = id;
        productName = name;
        quantity = qty;
        price = pr;
    }

    void displayProduct() {
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("Quantity     : " + quantity);
        System.out.println("Price        : ₹" + price);
        System.out.println("-----------------------------");
    }
}

class PurchaseOrder {
    int orderId;
    String supplierName;
    Product product;
    double totalAmount;

    void createOrder(int oid, String supplier, Product p) {
        orderId = oid;
        supplierName = supplier;
        product = p;
        totalAmount = product.quantity * product.price;
    }

    void displayOrder() {
        System.out.println("\n===== PURCHASE ORDER DETAILS =====");
        System.out.println("Order ID       : " + orderId);
        System.out.println("Supplier Name  : " + supplierName);
        product.displayProduct();
        System.out.println("Total Amount   : ₹" + totalAmount);
        System.out.println("==================================");
    }
}

public class InventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product p = new Product();
        PurchaseOrder po = new PurchaseOrder();

        System.out.println("===== INVENTORY PURCHASE ORDER SYSTEM =====");

        System.out.print("Enter Product ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String pname = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        p.addProduct(pid, pname, qty, price);

        System.out.print("\nEnter Order ID: ");
        int oid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Supplier Name: ");
        String supplier = sc.nextLine();

        po.createOrder(oid, supplier, p);

        po.displayOrder();

        sc.close();
    }
}