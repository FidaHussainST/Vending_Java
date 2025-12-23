import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for testing the VendingMachine class.
 * Tests various scenarios including successful purchases, insufficient payment,
 * and invalid slot selection.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class VendingMachineTest {
    /** VendingMachine instance for testing */
    private VendingMachine vendingMachine;

    /** Test products */
    private Product cola;
    private Product crisps;
    private Product water;

    /**
     * Setup method that runs before each test.
     * Initializes a vending machine with test products.
     */
    @BeforeEach
    public void setUp() {
        vendingMachine = new VendingMachine("TestVM");

        // Create test products
        cola = new Drink("Cola", 1.20, true);
        crisps = new Snack("Crisps", 0.80, 200);
        water = new Drink("Water", 0.90, false);

        // Add slots to vending machine
        vendingMachine.addSlot(cola, 5); // Slot 1
        vendingMachine.addSlot(crisps, 3); // Slot 2
        vendingMachine.addSlot(water, 2); // Slot 3
    }

    /**
     * Test that a product can be purchased successfully with sufficient payment.
     */
    @Test
    public void testVendWithSufficientPayment() {
        CoinPayment payment = new CoinPayment(5.00);
        Product purchased = vendingMachine.vend(1, payment);

        assertNotNull(purchased, "Product should be dispensed with sufficient payment");
        assertEquals("Cola", purchased.getName(), "Dispensed product should be Cola");
        assertEquals(3.80, payment.getBalance(), 0.01, "Balance should be reduced by product price");
    }

    /**
     * Test that a purchase fails when payment is insufficient.
     */
    @Test
    public void testVendWithInsufficientPayment() {
        CoinPayment payment = new CoinPayment(0.50);
        Product purchased = vendingMachine.vend(1, payment);

        assertNull(purchased, "Product should not be dispensed with insufficient payment");
        assertEquals(0.50, payment.getBalance(), 0.01, "Balance should remain unchanged");
    }

    /**
     * Test that a purchase fails when an invalid slot number is selected.
     */
    @Test
    public void testVendWithInvalidSlotNumber() {
        CoinPayment payment = new CoinPayment(5.00);

        // Test slot number too high
        Product purchased1 = vendingMachine.vend(10, payment);
        assertNull(purchased1, "Product should not be dispensed for invalid slot number (too high)");

        // Test slot number too low
        Product purchased2 = vendingMachine.vend(0, payment);
        assertNull(purchased2, "Product should not be dispensed for invalid slot number (too low)");

        // Test negative slot number
        Product purchased3 = vendingMachine.vend(-1, payment);
        assertNull(purchased3, "Product should not be dispensed for negative slot number");

        assertEquals(5.00, payment.getBalance(), 0.01, "Balance should remain unchanged for invalid slots");
    }

    /**
     * Test that the product price for a valid slot number is returned correctly.
     */
    @Test
    public void testShowProductPriceValidSlot() {
        double price1 = vendingMachine.getProductPrice(1);
        assertEquals(1.20, price1, 0.01, "Price for slot 1 should be 1.20");

        double price2 = vendingMachine.getProductPrice(2);
        assertEquals(0.80, price2, 0.01, "Price for slot 2 should be 0.80");

        double price3 = vendingMachine.getProductPrice(3);
        assertEquals(0.90, price3, 0.01, "Price for slot 3 should be 0.90");
    }

    /**
     * Test that invalid slot numbers return 0.0 for price.
     */
    @Test
    public void testShowProductPriceInvalidSlot() {
        double price = vendingMachine.getProductPrice(99);
        assertEquals(0.0, price, 0.01, "Invalid slot should return 0.0");
    }

    /**
     * Test that vending reduces the quantity in the slot.
     */
    @Test
    public void testVendReducesQuantity() {
        CoinPayment payment = new CoinPayment(10.00);

        int initialQuantity = vendingMachine.getSlots().get(0).getQuantity();
        vendingMachine.vend(1, payment);
        int finalQuantity = vendingMachine.getSlots().get(0).getQuantity();

        assertEquals(initialQuantity - 1, finalQuantity, "Quantity should decrease by 1 after vending");
    }

    /**
     * Test that vending from an empty slot fails.
     */
    @Test
    public void testVendFromEmptySlot() {
        CoinPayment payment = new CoinPayment(10.00);

        // Empty the slot
        vendingMachine.getSlots().get(2).setQuantity(0);

        Product purchased = vendingMachine.vend(3, payment);
        assertNull(purchased, "Product should not be dispensed from empty slot");
        assertEquals(10.00, payment.getBalance(), 0.01, "Balance should remain unchanged");
    }
}
