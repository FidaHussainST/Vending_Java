/**
 * Class representing a snack product in the vending machine.
 * Extends the Product class and adds a calories property.
 * 
 * @author Kushalpreet Kaur
 * @version 2.0
 */
public class Snack extends Product {
    /** The number of calories in the snack */
    private int calories;

    /**
     * Constructor to initialize a snack with name, price, and calories.
     * 
     * @param name     The name of the snack
     * @param price    The price of the snack in pounds
     * @param calories The number of calories in the snack
     */
    public Snack(String name, double price, int calories) {
        super(name, price);
        this.calories = calories;
    }

    /**
     * Gets the number of calories in the snack.
     * 
     * @return The calorie count
     */
    public int getCalories() {
        return calories;
    }

    /**
     * Sets the number of calories in the snack.
     * 
     * @param calories The new calorie count
     */
    public void setCalories(int calories) {
        this.calories = calories;
    }

    /**
     * Gets the category of this product.
     * 
     * @return The string "Snack"
     */
    @Override
    public String getCategory() {
        return "Snack";
    }
}
