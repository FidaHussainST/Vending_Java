/**
 * Exception thrown when an invalid slot number is selected.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class InvalidSlotException extends Exception {
    /** The invalid slot number */
    private int slotNumber;

    /**
     * Constructor with slot number.
     * 
     * @param slotNumber The invalid slot number
     */
    public InvalidSlotException(int slotNumber) {
        super("Invalid slot number: " + slotNumber);
        this.slotNumber = slotNumber;
    }

    /**
     * Gets the invalid slot number.
     * 
     * @return The slot number
     */
    public int getSlotNumber() {
        return slotNumber;
    }
}
