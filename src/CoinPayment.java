/**
 * Class representing a coin-based payment method for the vending machine.
 * Maintains a balance and allows payment validation.
 * Implements the PaymentMethod interface for flexibility.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class CoinPayment implements PaymentMethod {
    /** The current balance available for payment */
    private double balance;

    /**
     * Constructor to initialize a coin payment with a starting balance.
     * 
     * @param balance The initial balance in pounds
     */
    public CoinPayment(double balance) {
        this.balance = balance;
    }

    /**
     * Gets the current balance.
     * 
     * @return The current balance in pounds
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the balance.
     * 
     * @param balance The new balance in pounds
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Attempts to pay the specified amount.
     * If sufficient balance is available, deducts the amount and returns true.
     * Otherwise, returns false without modifying the balance.
     * 
     * @param amount The amount to pay in pounds
     * @return True if payment was successful, false if insufficient balance
     */
    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    /**
     * Gets the type of this payment method.
     * 
     * @return The string "Coin"
     */
    @Override
    public String getPaymentType() {
        return "Coin";
    }
}
