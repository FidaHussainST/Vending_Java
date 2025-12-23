/**
 * Exception thrown when there is insufficient payment for a product.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class InsufficientPaymentException extends Exception {
    /** The amount required */
    private double required;

    /** The amount provided */
    private double provided;

    /**
     * Constructor with required and provided amounts.
     * 
     * @param required The amount required
     * @param provided The amount provided
     */
    public InsufficientPaymentException(double required, double provided) {
        super(String.format("Insufficient payment: Required £%.2f, provided £%.2f", required, provided));
        this.required = required;
        this.provided = provided;
    }

    /**
     * Gets the required amount.
     * 
     * @return The required amount
     */
    public double getRequired() {
        return required;
    }

    /**
     * Gets the provided amount.
     * 
     * @return The provided amount
     */
    public double getProvided() {
        return provided;
    }
}
