# Vending Machine System - Part 2

**Author:** Kushalpreet Kaur  
**Version:** 2.0

## Project Overview

This project implements an extended vending machine system that can dispense multiple types of products from numbered slots. The system supports drinks and snacks, with flexible payment methods and comprehensive error handling.

## Class Structure

### Core Classes

1. **Product** (Abstract)
   - Base class for all products
   - Fields: `name`, `price`
   - Abstract method: `getCategory()`

2. **Drink** (extends Product)
   - Represents drink products
   - Additional field: `carbonated` (boolean)

3. **Snack** (extends Product)
   - Represents snack products
   - Additional field: `calories` (int)

4. **Slot**
   - Represents a slot in the vending machine
   - Fields: `product`, `quantity`
   - Methods: `dispenseOne()`, `addQuantity()`

5. **VendingMachine**
   - Main vending machine class
   - Fields: `machineID`, `slots` (ArrayList)
   - Methods: `addSlot()`, `showStock()`, `getProductPrice()`, `vend()`

6. **CoinPayment**
   - Handles coin-based payments
   - Fields: `balance`
   - Methods: `pay()`

## Compilation and Running

### Compile the Project
```powershell
cd "c:\Users\HP\Desktop\projects\zain\java proj\PROG1_cw1_part1_starter(1)\PROG1_cw1_part1_starter\vending\src"
javac Product.java Drink.java Snack.java Slot.java CoinPayment.java VendingMachine.java Main.java
```

### Run Stage 1 Tests
Edit `Main.java` and uncomment the `stage1Test()` call in the main method.
```powershell
java Main
```

### Run Stage 2 Tests
The default main method runs Stage 2 tests.
```powershell
java Main
```

### Run JUnit Tests (Stage 3)
To run the JUnit tests, you need to add JUnit 5 to your project:

1. Download JUnit 5 JARs or use a build tool (Maven/Gradle)
2. Compile with JUnit on classpath:
```powershell
javac -cp ".;junit-platform-console-standalone-1.9.3.jar" VendingMachineTest.java
```
3. Run tests:
```powershell
java -jar junit-platform-console-standalone-1.9.3.jar --class-path . --scan-classpath
```

## Features Implemented

### Stage 1 ✓
- Product hierarchy (Product, Drink, Snack)
- Slot class with quantity management
- Robust error handling for empty slots
- Complete Javadoc documentation

### Stage 2 ✓
- CoinPayment class with balance management
- Refactored VendingMachine with ArrayList of Slots
- Methods: addSlot(), showStock(), getProductPrice(), vend()
- Validation for invalid slots and insufficient payment

### Stage 3 ✓
- Comprehensive JUnit test class (VendingMachineTest)
- Tests for:
  - Successful purchase with sufficient payment
  - Failed purchase with insufficient payment
  - Invalid slot number handling
  - Product price retrieval
  - Quantity reduction after vending
  - Empty slot handling

### Stage 4 Enhancements ✓
See STAGE4_ENHANCEMENTS.md for detailed information about enhanced features.

## Testing Results

### Stage 1 Output
```
Drink £1.20
1.2
Drink £1.20 - Quantity: 5
Drink £1.20 - Quantity: 1
Drink £1.20 - Quantity: 0
Error: Cannot dispense from empty slot!
Drink £1.20 - Quantity: 0
```

### Stage 2 Output
```
=== Stage 2 Test ===

Price is £1.20
=== Vending Machine Stock ===
Slot 1: Drink £1.20 - Quantity: 2
Slot 2: Snack £0.80 - Quantity: 1
=============================
Dispensed: Drink £1.20

=== End of Test ===
```

## Error Handling

The system includes robust error handling for:
- Empty slot dispensing attempts
- Invalid slot number selection
- Insufficient payment
- Out of stock items

## Documentation

Full Javadoc documentation is available for all public classes and methods. To generate HTML documentation:

```powershell
javadoc -d doc *.java
```

The documentation will be generated in the `doc` folder.

## Project Structure

```
vending/
├── src/
│   ├── Product.java
│   ├── Drink.java
│   ├── Snack.java
│   ├── Slot.java
│   ├── CoinPayment.java
│   ├── VendingMachine.java
│   ├── VendingMachineTest.java
│   ├── Main.java
│   └── [Enhanced classes for Stage 4]
├── doc/
│   └── [Javadoc HTML files]
├── README.md
└── STAGE4_ENHANCEMENTS.md
```

## Notes

- All classes include comprehensive Javadoc comments
- The system uses 1-indexed slot numbers for user-friendliness
- Prices are displayed with 2 decimal places
- The ArrayList implementation allows for dynamic slot management
