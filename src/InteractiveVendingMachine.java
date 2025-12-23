import java.util.Scanner;

/**
 * Enhanced interactive vending machine application with menu-driven interface.
 * Demonstrates Stage 4 enhancements including:
 * - PaymentMethod interface usage
 * - Multiple payment types (Coin and Card)
 * - Custom exceptions
 * - Interactive user interface
 * - Enhanced robustness
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class InteractiveVendingMachine {
    private VendingMachine machine;
    private Scanner scanner;

    /**
     * Constructor initializes the vending machine and scanner.
     */
    public InteractiveVendingMachine() {
        machine = new VendingMachine("VM-001");
        scanner = new Scanner(System.in);
        initializeStock();
    }

    /**
     * Initializes the vending machine with sample products.
     */
    private void initializeStock() {
        machine.addSlot(new Drink("Cola", 1.20, true), 5);
        machine.addSlot(new Drink("Water", 0.90, false), 8);
        machine.addSlot(new Drink("Orange Juice", 1.50, false), 4);
        machine.addSlot(new Snack("Crisps", 0.80, 200), 10);
        machine.addSlot(new Snack("Chocolate Bar", 1.00, 250), 7);
        machine.addSlot(new Snack("Cookies", 0.95, 180), 6);
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   VENDING MACHINE - MAIN MENU      ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ 1. View Stock                      ║");
        System.out.println("║ 2. Purchase Product                ║");
        System.out.println("║ 3. View Product Price              ║");
        System.out.println("║ 4. Restock Slot (Admin)            ║");
        System.out.println("║ 5. Exit                            ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }

    /**
     * Handles the purchase process.
     */
    private void handlePurchase() {
        System.out.println("\n--- Purchase Product ---");
        machine.showStock();

        System.out.print("\nEnter slot number: ");
        int slotNumber;
        try {
            slotNumber = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input! Please enter a number.");
            return;
        }

        // Validate slot number
        if (slotNumber < 1 || slotNumber > machine.getSlots().size()) {
            System.out.println("Error: Invalid slot number!");
            return;
        }

        double price = machine.getProductPrice(slotNumber);
        if (price == 0.0) {
            return; // Error already displayed
        }

        System.out.format("Price: £%.2f%n", price);

        // Choose payment method
        System.out.println("\nSelect payment method:");
        System.out.println("1. Coin Payment");
        System.out.println("2. Card Payment");
        System.out.print("Enter choice: ");

        int paymentChoice;
        try {
            paymentChoice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input!");
            return;
        }

        PaymentMethod payment = null;

        if (paymentChoice == 1) {
            System.out.print("Enter amount to insert: £");
            try {
                double amount = Double.parseDouble(scanner.nextLine());
                if (amount < 0) {
                    System.out.println("Error: Amount cannot be negative!");
                    return;
                }
                payment = new CoinPayment(amount);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid amount!");
                return;
            }
        } else if (paymentChoice == 2) {
            System.out.print("Enter card number: ");
            String cardNumber = scanner.nextLine();
            System.out.print("Enter credit limit: £");
            try {
                double creditLimit = Double.parseDouble(scanner.nextLine());
                if (creditLimit < 0) {
                    System.out.println("Error: Credit limit cannot be negative!");
                    return;
                }
                payment = new CardPayment(cardNumber, creditLimit);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid credit limit!");
                return;
            }
        } else {
            System.out.println("Error: Invalid payment method!");
            return;
        }

        // Attempt purchase
        Product product = machine.vend(slotNumber, payment);
        if (product != null) {
            System.out.println("\n✓ Success! Dispensed: " + product);
            System.out.format("Remaining balance: £%.2f%n", payment.getBalance());
        } else {
            System.out.println("\n✗ Purchase failed!");
        }
    }

    /**
     * Handles viewing product price.
     */
    private void handleViewPrice() {
        System.out.println("\n--- View Product Price ---");
        System.out.print("Enter slot number: ");
        try {
            int slotNumber = Integer.parseInt(scanner.nextLine());
            double price = machine.getProductPrice(slotNumber);
            if (price > 0.0) {
                System.out.format("Price for slot %d: £%.2f%n", slotNumber, price);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input!");
        }
    }

    /**
     * Handles restocking a slot (admin function).
     */
    private void handleRestock() {
        System.out.println("\n--- Restock Slot (Admin) ---");
        machine.showStock();

        System.out.print("\nEnter slot number to restock: ");
        try {
            int slotNumber = Integer.parseInt(scanner.nextLine());
            if (slotNumber < 1 || slotNumber > machine.getSlots().size()) {
                System.out.println("Error: Invalid slot number!");
                return;
            }

            System.out.print("Enter quantity to add: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            if (quantity < 0) {
                System.out.println("Error: Quantity cannot be negative!");
                return;
            }

            Slot slot = machine.getSlots().get(slotNumber - 1);
            slot.addQuantity(quantity);
            System.out.println("✓ Restocked successfully!");
            System.out.format("New quantity: %d%n", slot.getQuantity());

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input!");
        }
    }

    /**
     * Main run loop for the interactive menu.
     */
    public void run() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║  Welcome to the Vending Machine!   ║");
        System.out.println("╚════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println();
                    machine.showStock();
                    break;
                case "2":
                    handlePurchase();
                    break;
                case "3":
                    handleViewPrice();
                    break;
                case "4":
                    handleRestock();
                    break;
                case "5":
                    System.out.println("\nThank you for using the vending machine!");
                    running = false;
                    break;
                default:
                    System.out.println("\nError: Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    /**
     * Main method to run the interactive vending machine.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        InteractiveVendingMachine app = new InteractiveVendingMachine();
        app.run();
    }
}
