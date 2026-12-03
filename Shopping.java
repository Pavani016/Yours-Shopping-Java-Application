import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

class Product {
    int id; String name; int price;
    Product(int id, String name, int price) {
        this.id = id; this.name = name; this.price = price;
    }
}
class CartItem {
    Product product; int qty;
    CartItem(Product p, int qty) { this.product = p; this.qty = qty; }
}

public class Shopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(101, "Kanchi Pattu Saree", 4999));
        products.add(new Product(102, "Georgette Saree", 1299));
        products.add(new Product(103, "Cotton Kurti", 899));
        products.add(new Product(104, "Gold Jhumkas", 799));
        products.add(new Product(105, "Lipstick Combo", 499));

        ArrayList<CartItem> cart = new ArrayList<>();
        System.out.println("=== YOURS SHOPPING - Welcome Pavani! ===");

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Customer - Shopping Cheyyali");
            System.out.println("2. Admin - Owner Panel");
            System.out.println("3. Exit");
            System.out.println("Nee Choice:");
            int mainChoice = sc.nextInt();

            if (mainChoice == 2) {
                System.out.println("Admin Password ivvu (Hint: 1234):");
                int pass = sc.nextInt();
                if (pass != 1234) { System.out.println("Wrong Password!"); continue; }
                System.out.println("\n--- ADMIN PANEL ---");
                System.out.println("1. Kottha Product Add Cheyyali");
                System.out.println("2. Price Marchali");
                System.out.println("3. Product Delete Cheyyali");
                System.out.println("4. Products Chudali");
                System.out.println("Choice:");
                int adminChoice = sc.nextInt();
                if (adminChoice == 1) {
                    System.out.println("Kottha Product ID ivvu:"); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Product Peru ivvu:"); String name = sc.nextLine();
                    System.out.println("Price ivvu:"); int price = sc.nextInt();
                    products.add(new Product(id, name, price));
                    System.out.println(name + " Add ayyindi! Super Owner!");
                } else if (adminChoice == 2) {
                    System.out.println("Price marchalsina Product ID ivvu:"); int id = sc.nextInt();
                    for (Product p : products) {
                        if (p.id == id) {
                            System.out.println("Kottha Price ivvu:"); int newPrice = sc.nextInt();
                            p.price = newPrice;
                            System.out.println(p.name + " Price Rs." + newPrice + " ki marchindi!");
                        }
                    }
                } else if (adminChoice == 3) {
                    System.out.println("Delete cheyalsina Product ID ivvu:"); int id = sc.nextInt();
                    products.removeIf(p -> p.id == id);
                    System.out.println("Product Delete ayyindi!");
                } else if (adminChoice == 4) {
                    for (Product p : products) System.out.println(p.id + "  " + p.name + " - Rs." + p.price);
                }
            }
            else if (mainChoice == 1) {
                // --- CUSTOMER SHOPPING ---
                while (true) {
                    System.out.println("\n--- CUSTOMER MENU ---");
                    System.out.println("1. Products Chudali");
                    System.out.println("2. Cart lo Add Cheyyali");
                    System.out.println("3. Cart Chudali");
                    System.out.println("4. Remove Cheyyali");
                    System.out.println("5. Checkout");
                    System.out.println("6. Back to Main Menu");
                    System.out.println("Choice:");
                    int choice = sc.nextInt();
                    if (choice == 1) {
                        for (Product p : products) System.out.println(p.id + "  " + p.name + " - Rs." + p.price);
                    } else if (choice == 2) {
                        System.out.println("Product ID:"); int id = sc.nextInt();
                        System.out.println("Quantity:"); int qty = sc.nextInt();
                        for (Product p : products) if (p.id == id) { cart.add(new CartItem(p, qty)); System.out.println(p.name + " Product Added!"); }
                    } else if (choice == 3) {
                        if (cart.isEmpty()) System.out.println("Cart Is Empty!");
                        else for (CartItem c : cart) System.out.println(c.product.name + " x " + c.qty + " = Rs." + (c.product.price * c.qty));
                    } else if (choice == 4) {
                        System.out.println("Remove ID:"); int id = sc.nextInt();
                        cart.removeIf(c -> c.product.id == id);
                        System.out.println("Removed item from the Cart!");
                    } else if (choice == 5) {
                        if (cart.isEmpty()) { System.out.println("Cart Is Empty!"); continue; }
                        int total = 0;
                        for (CartItem c : cart) { int cost = c.product.price * c.qty; System.out.println(c.product.name + " x " + c.qty + " = Rs." + cost); total += cost; }
                        System.out.println("TOTAL: Rs." + total);
                        int discount = 0;
                        if (total >= 5000) { discount = total * 10 / 100; System.out.println("Discount 10%: - Rs." + discount); }
                        int finalBill = total - discount;
                        System.out.println("FINAL BILL: Rs." + finalBill);
                        sc.nextLine();
                        System.out.println("Name Please?"); String name = sc.nextLine();
                        System.out.println("Address?"); String address = sc.nextLine();
                        System.out.println("Phone?"); String phone = sc.nextLine();
                        System.out.println("Payment: 1.UPI 2.COD 3.Card"); int pay = sc.nextInt();
                        String payMethod = pay == 1 ? "UPI" : pay == 3 ? "Card" : "Cash on Delivery";
                        int orderId = 1000 + new Random().nextInt(9000);
                        System.out.println("\nORDER CONFIRMED! Order ID: YOURS" + orderId);
                        System.out.println("Name: " + name + " | Address: " + address + " | Payment: " + payMethod + " | Amount: Rs." + finalBill);
                        cart.clear();
                        break;
                    } else if (choice == 6) break;
                }
            }
            else if (mainChoice == 3) { System.out.println("Bye Pavani!"); break; }
        }
        sc.close();
    }
}