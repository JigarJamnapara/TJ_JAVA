
// Try-Catch in Java:
//
// try block:
// Contains code that may generate an exception.
//
// catch block:
// Handles the exception generated inside the try block.
// It prevents the program from terminating abnormally
// when a matching exception is caught.


public class TJ_77_Try_Catch {

    public static void main(String[] args) {

        // Example 1: ArithmeticException
        // Dividing an integer by zero generates an exception.

        try {

            int a = 10;
            int b = 0;

            // Risky code: Division by zero.
            int result = a / b;

            // This statement will not execute because
            // an exception occurs in the previous statement.
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {

            // Catch block handles ArithmeticException.
            // getMessage() returns the exception message.
            System.out.println("Cannot divide by zero!");

            // Prints the actual exception message.
            System.out.println("Exception: " + e.getMessage());
        }


        // Example 2: ArrayIndexOutOfBoundsException
        // Accessing an invalid array index generates an exception.

        try {

            int[] numbers = {10, 20, 30};

            // Valid indexes are 0, 1, and 2.
            // Index 5 does not exist.
            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            // Handles invalid array index exception.
            System.out.println("Invalid array index!");

            System.out.println("Exception: " + e.getMessage());
        }


        // This statement executes after both try-catch blocks.
        System.out.println("Program continues...");
    }
}
/*
Expected Output
Cannot divide by zero!
Exception: / by zero
Invalid array index!
Exception: Index 5 out of bounds for length 3
Program continues...

Understanding Try-Catch flow
Start Program
    ||
Execute try block
    ||
No Exception(Skip catch block) <====> Exception Occurs(Execute matching catch block)
    ||
Continue Program Execution


Important Try-Catch concepts
Keyword / Method ===>	Explanation
try	===> Contains potentially risky code.
catch ===>	Handles matching exceptions.
Exception e	===> Reference variable for the exception object.
e.getMessage() ===>	Returns the exception message.
e.printStackTrace()	===> Prints exception details and stack trace.
===================================================================================
Example: Without try-catch vs with try-catch
Without try-catch:
int a = 10;
int b = 0;
int result = a / b;
System.out.println(result);
System.out.println("Program continues");

The program terminates abnormally after the ArithmeticException. The last statement 
does not execute.
===================================================================================
With try-catch:
try {
    int a = 10;
    int b = 0;
    int result = a / b;
    System.out.println(result);

} catch (ArithmeticException e) {
    System.out.println("Exception handled!");
}
System.out.println("Program continues");

Output:
Exception handled!
Program continues
===================================================================================
Practice questions
Try to understand these three exceptions:
1. ArithmeticException – Division by zero.
2. ArrayIndexOutOfBoundsException – Accessing an invalid array index.
3. NumberFormatException – Converting an invalid String into a number.
Practice task: Write a Java program that converts "123ABC" into an integer using Integer.parseInt() and handles the exception using try-catch.

Remember
 The try block contains risky code, and the catch block handles the exception. 
 A matching catch block allows the program to continue instead of terminating abnormally.
Only test


*/
