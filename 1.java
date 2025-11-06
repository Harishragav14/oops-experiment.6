import java.util.Scanner;

abstract class Device {
    protected String deviceId;
    protected String brand;
    protected double price;

    public Device(String deviceId, String brand, double price) {
        this.deviceId = deviceId;
        this.brand = brand;
        this.price = price;
    }

    public abstract void displayDetails();
}

interface Discountable {
    void applyDiscount(double percentage);
    double finalPrice();
}

class Smartphone extends Device implements Discountable {

    private double discountedPrice;

    public Smartphone(String deviceId, String brand, double price) {
        super(deviceId, brand, price);
        this.discountedPrice = price;
    }

    @Override
    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            System.out.println("Invalid discount percentage!");
            return;
        }
        discountedPrice = price - (price * percentage / 100);
        System.out.println("Discount applied successfully!");
    }

    @Override
    public double finalPrice() {
        return discountedPrice;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----- Smartphone Details -----");
        System.out.println("Device ID : " + deviceId);
        System.out.println("Brand     : " + brand);
        System.out.println("Base Price: ₹" + price);
        System.out.println("Final Price after Discount: ₹" + finalPrice());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Smartphone smartphone = null;

        while (true) {
            System.out.println("\n====== Smart Device Store Menu ======");
            System.out.println("1. Add Smartphone");
            System.out.println("2. Apply Discount");
            System.out.println("3. View Device Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Device ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    smartphone = new Smartphone(id, brand, price);
                    System.out.println("Smartphone Added Successfully!");
                    break;

                case 2:
                    if (smartphone == null) {
                        System.out.println("No smartphone added yet!");
                    } else {
                        System.out.print("Enter Discount Percentage: ");
                        double percent = sc.nextDouble();
                        smartphone.applyDiscount(percent);
                    }
                    break;

                case 3:
                    if (smartphone == null) {
                        System.out.println("No smartphone available to display.");
                    } else {
                        smartphone.displayDetails();
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
