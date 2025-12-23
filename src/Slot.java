/**
 * Class representing a slot in the vending machine.
 * Each slot contains a product and tracks the quantity available.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class Slot {
    /** The product stored in this slot */
    private Product product;

    /** The quantity of the product available in this slot */
    private int quantity;

    /**
     * Constructor to initialize a slot with a product and quantity.
     * 
     * @param product  The product to be stored in this slot
     * @param quantity The initial quantity of the product
     */
    public Slot(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Gets the product in this slot.
     * 
     * @return The product stored in this slot
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product in this slot.
     * 
     * @param product The new product to store in this slot
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    /**
     * Gets the quantity of product available in this slot.
     * 
     * @return The current quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of product in this slot.
     * 
     * @param quantity The new quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Adds a specified quantity to the current stock.
     * 
     * @param amount The amount to add to the quantity
     */
    public void addQuantity(int amount) {
        this.quantity += amount;
    }

    /**
     * Dispenses one item from this slot by decrementing the quantity.
     * If the slot is empty, displays an error message and does not dispense.
     */
    public void dispenseOne() {
        if (quantity > 0) {
            quantity--;
        } else {
            System.out.println("Error: Cannot dispense from empty slot!");
        }
    }

    /**
     * Returns a string representation of the slot.
     * 
     * @return A string showing the product details and quantity
     */
    @Override
    public String toString() {
        return String.format("%s - Quantity: %d", product.toString(), quantity);
    }
}
