/**
 * Class representing a drink product in the vending machine.
 * Extends the Product class and adds a carbonated property.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class Drink extends Product {
    /** Indicates whether the drink is carbonated */
    private boolean carbonated;

    /**
     * Constructor to initialize a drink with name, price, and carbonation status.
     * 
     * @param name       The name of the drink
     * @param price      The price of the drink in pounds
     * @param carbonated True if the drink is carbonated, false otherwise
     */
    public Drink(String name, double price, boolean carbonated) {
        super(name, price);
        this.carbonated = carbonated;
    }

    /**
     * Gets the carbonation status of the drink.
     * 
     * @return True if the drink is carbonated, false otherwise
     */
    public boolean isCarbonated() {
        return carbonated;
    }

    /**
     * Sets the carbonation status of the drink.
     * 
     * @param carbonated True if the drink is carbonated, false otherwise
     */
    public void setCarbonated(boolean carbonated) {
        this.carbonated = carbonated;
    }

    /**
     * Gets the category of this product.
     * 
     * @return The string "Drink"
     */
    @Override
    public String getCategory() {
        return "Drink";
    }
}
