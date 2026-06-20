import java.util.ArrayList;
import java.util.Scanner;

class FoodItem {

    private int id;
    private String name;
    private double price;

    FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class OrderItem extends FoodItem {

    private int quantity;

    OrderItem(int id, String name, double price, int quantity) {
        super(id, name, price);
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return getPrice() * quantity;
    }
}

class Bill {

    ArrayList<OrderItem> orders = new ArrayList<>();

    public void addItem(OrderItem item) {
        orders.add(item);
    }

    public void generateBill() {

        double total = 0;

        System.out.println("\n========== RESTAURANT BILL ==========");

        System.out.printf("%-15s %-10s %-10s\n",
                "Item", "Qty", "Price");

        for(OrderItem item : orders) {

            System.out.printf("%-15s %-10d %-10.2f\n",
                    item.getName(),
                    item.getQuantity(),
                    item.getTotalPrice());

            total += item.getTotalPrice();
        }

        double gst = total * 0.05;
        double finalAmount = total + gst;

        System.out.println("-------------------------------------");
        System.out.println("Total Amount : Rs." + total);
        System.out.println("GST (5%)     : Rs." + gst);
        System.out.println("Final Bill   : Rs." + finalAmount);
        System.out.println("=====================================");
    }
}

public class rest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodItem[] menu = {

            new FoodItem(1, "Burger", 120),
            new FoodItem(2, "Pizza", 250),
            new FoodItem(3, "Pasta", 180),
            new FoodItem(4, "Coffee", 80),
            new FoodItem(5, "Sandwich", 100)
        };

        Bill bill = new Bill();

        int choice;

        for( ; ; ) {

            System.out.println("\n========= MENU =========");

            for(FoodItem item : menu) {

                System.out.println(
                        item.getId() + ". " +
                        item.getName() +
                        " - Rs." + item.getPrice()
                );
            }

            System.out.println("0. Generate Bill & Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if(choice == 0) {
                break;
            }

            boolean found = false;

            for(FoodItem item : menu) {

                if(item.getId() == choice) {

                    found = true;

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    OrderItem order = new OrderItem(
                            item.getId(),
                            item.getName(),
                            item.getPrice(),
                            qty
                    );

                    bill.addItem(order);

                    System.out.println("Item Added Successfully!");
                }
            }

            if(!found) {
                System.out.println("Invalid Choice!");
            }
        }

        bill.generateBill();

        sc.close();
    }
}