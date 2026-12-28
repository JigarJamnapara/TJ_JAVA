
// Multiple Catch Blocks in Java:
//
// We can use multiple catch blocks with a single try block.
// Each catch block handles a different type of exception.
//
// When an exception occurs inside the try block:
// 1. Java checks the catch blocks from top to bottom.
// 2. The first matching catch block is executed.
// 3. The remaining catch blocks are skipped.
// 4. Program execution continues after the try-catch structure.


public class TJ_78_Try_With_Multiple_Catch {

    public static void main(String[] args) {

        // Example 1: ArithmeticException
        // Example 2: ArrayIndexOutOfBoundsException

        try {

            int a = 10;
            int b = 0;

            // Risky operation: Division by zero.
            // This statement generates ArithmeticException.
            int result = a / b;

            System.out.println("Result: " + result);

            // This statement will not execute because
            // the exception occurs before this line.
            int[] numbers = {10, 20, 30};

            // Index 5 does not exist.
            System.out.println(numbers[5]);

        }

        // First catch block:
        // Handles ArithmeticException.
        catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");
            System.out.println(e.getMessage());
        }

        // Second catch block:
        // Handles ArrayIndexOutOfBoundsException.
        catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index!");
            System.out.println(e.getMessage());
        }

        // Third catch block:
        // Handles other exceptions that are not handled
        // by the previous specific catch blocks.
        catch (Exception e) {

            System.out.println("Something went wrong!");
            System.out.println(e.getMessage());
        }

        // This statement executes after exception handling.
        System.out.println("Program continues...");
    }
}
/*
Expected Output
Cannot divide by zero!
/ by zero
Program continues...

Why does ArrayIndexOutOfBoundsException not execute?
Because the first exception occurs at:
int result = a / b;

After that exception, Java immediately transfers control to the matching catch block. 
The remaining statements inside the try block are skipped.


*/