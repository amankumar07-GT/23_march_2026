public class Calculator {
    // This is a user-defined method named 'add'
    public int add(int a, int b) {
        int sum = a + b; // Method body
        return sum; // Returns an integer value
    }

    // The main method is the entry point for any Java program
    public static void main(String[] args) {
        Calculator myCalc = new Calculator(); // Create an object of the class
        int result = myCalc.add(5, 3); // Call the add method with arguments 5 and 3
        System.out.println("The sum is: " + result); // Prints the result
    }
}