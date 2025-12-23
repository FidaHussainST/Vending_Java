/**
 * Interface for payment methods in the vending machine.
 * This interface allows for different payment implementations (coins, cards,
 * etc.)
 * without modifying the VendingMachine class.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public interface PaymentMethod {
    /**
     * Attempts to pay the specified amount using this payment method.
     * 
     * @param amount The amount to pay in pounds
     * @return True if payment was successful, false otherwise
     */
    boolean pay(double amount);

    /**
     * Gets the current balance or available funds for this payment method.
     * 
     * @return The available balance in pounds
     */
    double getBalance();

    /**
     * Gets the name of this payment method.
     * 
     * @return The payment method name (e.g., "Coin", "Card")
     */
    String getPaymentType();
}
