public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 1 TESTS ===");
        // Task 1 Step 3: Create instance and print values
        VendingMachine vm1 = new VendingMachine(5, 7, 2.50, 2.20);
        System.out.println(vm1);

        // Task 1 Step 6: Test getter methods
        System.out.println("\nTesting getter methods:");
        System.out.println("Stock with milk: " + vm1.getStockWithMilk());
        System.out.println("Stock without milk: " + vm1.getStockWithoutMilk());
        System.out.println("Price with milk: " + vm1.getPriceWithMilk());
        System.out.println("Price without milk: " + vm1.getPriceWithoutMilk());
        System.out.println("Balance: " + vm1.getBalance());

        // Test setter methods
        System.out.println("\nTesting setter methods:");
        System.out.println("Original price with milk: " + vm1.getPriceWithMilk());
        vm1.setPriceWithMilk(2.75);
        System.out.println("New price with milk: " + vm1.getPriceWithMilk());

        System.out.println("\n=== TASK 2 TESTS ===");
        // Task 2 Step 6: Comprehensive testing
        VendingMachine vm2 = new VendingMachine(5, 7, 2.50, 2.20);

        // View current stock
        System.out.println("\nInitial stock:");
        vm2.showStock();

        // Insert money
        System.out.println("\nInserting money:");
        vm2.insertMoney(10.00);

        // Purchase products
        System.out.println("\nPurchasing coffee with milk:");
        vm2.vend(true);
        System.out.println("\nPurchasing coffee without milk:");
        vm2.vend(false);

        // Get change
        System.out.println("\nGetting change:");
        double change = vm2.getChange();
        System.out.println("Change returned: £" + String.format("%.2f", change));

        // Add more stock and check
        System.out.println("\nAdding stock (3 with milk, 2 without milk):");
        vm2.addStock(3, 2);
        vm2.showStock();

        System.out.println("\n=== TASK 3 TESTS ===");
        VendingMachine vm3 = new VendingMachine(5, 0, 2.50, 2.20);

        // Test 1: Try to purchase with insufficient balance
        System.out.println("\nTest 1: Insufficient balance");
        vm3.insertMoney(1.00);
        vm3.vend(true); // Price is 2.50, balance is 1.00

        // Test 2: Try to purchase out of stock item
        System.out.println("\nTest 2: Out of stock");
        vm3.insertMoney(5.00);
        vm3.vend(false); // Coffee without milk is out of stock

        // Test 3: Add stock exceeding maximum
        System.out.println("\nTest 3: Exceeding maximum stock");
        System.out.println("Current stock:");
        vm3.showStock();
        System.out.println("Adding 8 cups of each (should cap at 10):");
        vm3.addStock(8, 8);
        vm3.showStock();
    }
}