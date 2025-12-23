import java.util.ArrayList;

/**
 * Class representing a vending machine that can dispense multiple products from
 * numbered slots.
 * This is an extended version that supports arbitrary products in multiple
 * slots.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class VendingMachine {
    /** The unique identifier for this vending machine */
    private String machineID;

    /** Collection of slots in the vending machine */
    private ArrayList<Slot> slots;

    /**
     * Constructor to initialize a vending machine with a machine ID.
     * 
     * @param machineID The unique identifier for this vending machine
     */
    public VendingMachine(String machineID) {
        this.machineID = machineID;
        this.slots = new ArrayList<>();
    }

    /**
     * Gets the machine ID.
     * 
     * @return The machine ID
     */
    public String getMachineID() {
        return machineID;
    }

    /**
     * Sets the machine ID.
     * 
     * @param machineID The new machine ID
     */
    public void setMachineID(String machineID) {
        this.machineID = machineID;
    }

    /**
     * Gets the list of slots.
     * 
     * @return The ArrayList of slots
     */
    public ArrayList<Slot> getSlots() {
        return slots;
    }

    /**
     * Adds a new slot to the vending machine with the specified product and
     * quantity.
     * 
     * @param product  The product to add to the new slot
     * @param quantity The initial quantity of the product
     */
    public void addSlot(Product product, int quantity) {
        Slot newSlot = new Slot(product, quantity);
        slots.add(newSlot);
    }

    /**
     * Displays the current stock in all slots of the vending machine.
     * Shows slot number, product details, and quantity for each slot.
     */
    public void showStock() {
        System.out.println("=== Vending Machine Stock ===");
        for (int i = 0; i < slots.size(); i++) {
            System.out.format("Slot %d: %s%n", i + 1, slots.get(i));
        }
        System.out.println("=============================");
    }

    /**
     * Gets the price of the product in the specified slot.
     * 
     * @param slotNumber The slot number (1-indexed)
     * @return The price of the product in the slot, or 0.0 if slot number is
     *         invalid
     */
    public double getProductPrice(int slotNumber) {
        if (slotNumber < 1 || slotNumber > slots.size()) {
            System.out.println("Error: Invalid slot number!");
            return 0.0;
        }
        return slots.get(slotNumber - 1).getProduct().getPrice();
    }

    /**
     * Vends a product from the specified slot using the provided payment method.
     * Validates the slot number, checks payment, and dispenses the product if
     * successful.
     * 
     * @param slotNumber The slot number to vend from (1-indexed)
     * @param payment    The CoinPayment object to use for payment
     * @return The Product object if successful, null if unsuccessful
     */
    public Product vend(int slotNumber, CoinPayment payment) {
        // Validate slot number
        if (slotNumber < 1 || slotNumber > slots.size()) {
            System.out.println("Error: Invalid slot number!");
            return null;
        }

        Slot selectedSlot = slots.get(slotNumber - 1);

        // Check if slot has stock
        if (selectedSlot.getQuantity() <= 0) {
            System.out.println("Error: Selected slot is out of stock!");
            return null;
        }

        Product product = selectedSlot.getProduct();
        double price = product.getPrice();

        // Attempt payment
        if (!payment.pay(price)) {
            System.out.println("Error: Insufficient payment!");
            return null;
        }

        // Dispense product
        selectedSlot.dispenseOne();
        return product;
    }

    /**
     * Vends a product from the specified slot using the provided payment method.
     * This overloaded version accepts any PaymentMethod implementation.
     * Validates the slot number, checks payment, and dispenses the product if
     * successful.
     * 
     * @param slotNumber The slot number to vend from (1-indexed)
     * @param payment    The PaymentMethod object to use for payment
     * @return The Product object if successful, null if unsuccessful
     */
    public Product vend(int slotNumber, PaymentMethod payment) {
        // Validate slot number
        if (slotNumber < 1 || slotNumber > slots.size()) {
            System.out.println("Error: Invalid slot number!");
            return null;
        }

        Slot selectedSlot = slots.get(slotNumber - 1);

        // Check if slot has stock
        if (selectedSlot.getQuantity() <= 0) {
            System.out.println("Error: Selected slot is out of stock!");
            return null;
        }

        Product product = selectedSlot.getProduct();
        double price = product.getPrice();

        // Attempt payment
        if (!payment.pay(price)) {
            System.out.println("Error: Insufficient payment!");
            return null;
        }

        // Dispense product
        selectedSlot.dispenseOne();
        return product;
    }
}