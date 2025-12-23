/**
 * Abstract base class representing a product in the vending machine.
 * This class provides common properties for all products including name and
 * price.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public abstract class Product {
    /** The name of the product */
    private String name;

    /** The price of the product in pounds */
    private double price;

    /**
     * Constructor to initialize a product with name and price.
     * 
     * @param name  The name of the product
     * @param price The price of the product in pounds
     */
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Gets the name of the product.
     * 
     * @return The product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * 
     * @param name The new product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the price of the product.
     * 
     * @return The product price in pounds
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     * 
     * @param price The new product price in pounds
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Abstract method to get the category of the product.
     * Must be implemented by subclasses to return their specific category.
     * 
     * @return The category name of the product
     */
    public abstract String getCategory();

    /**
     * Returns a string representation of the product.
     * 
     * @return A string containing the category and price
     */
    @Override
    public String toString() {
        return String.format("%s £%.2f", getCategory(), price);
    }
}
