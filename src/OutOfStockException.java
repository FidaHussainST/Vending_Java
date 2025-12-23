/**
 * Exception thrown when a slot is out of stock.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class OutOfStockException extends Exception {
    /** The slot number that is out of stock */
    private int slotNumber;

    /**
     * Constructor with slot number.
     * 
     * @param slotNumber The slot number that is out of stock
     */
    public OutOfStockException(int slotNumber) {
        super("Slot " + slotNumber + " is out of stock!");
        this.slotNumber = slotNumber;
    }

    /**
     * Gets the slot number.
     * 
     * @return The slot number
     */
    public int getSlotNumber() {
        return slotNumber;
    }
}
