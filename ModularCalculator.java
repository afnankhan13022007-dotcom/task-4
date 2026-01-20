
public class ModularCalculator {

    // Addition methods (Method Overloading)
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Division with exception handling
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) a / b;
    }

    // Utility method to display result
    public static void displayResult(String operation, double result) {
        System.out.println(operation + " Result: " + result);
    }

    // Demonstrating pass-by-value
    public static void modifyValue(int x) {
        x = x + 10;
        System.out.println("Inside method, value is: " + x);
    }

    // Main method (Testing each method independently)
    public static void main(String[] args) {

        // Method overloading demo
        displayResult("Addition (int)", add(10, 20));
        displayResult("Addition (double)", add(10.5, 5.5));

        // Other operations
        displayResult("Subtraction", subtract(20, 10));
        displayResult("Multiplication", multiply(5, 4));

        // Exception handling demo
        try {
            displayResult("Division", divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Pass-by-value demonstration
        int number = 50;
        System.out.println("Before method call, value is: " + number);
        modifyValue(number);
        System.out.println("After method call, value is: " + number);
    }
}
