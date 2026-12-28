
public class TJ_84_Try_With_Resources {

    public static void main(String[] args) {

        // Declare and initialize two integer variables.
        int i = 0;
        int j = 0;

        // ==========================================
        // 1. TRY BLOCK
        // ==========================================

        try {

            // Performing division.
            // Example: 18 / 0
            //
            // Dividing any number by zero causes
            // ArithmeticException in Java.

            j = 18 / i;

            // This statement will NOT execute because
            // an exception occurs in the previous statement.
            System.out.println("Display try block");

        }

        // ==========================================
        // 2. CATCH BLOCK
        // ==========================================

        catch (Exception e) {

            // Catch block handles the exception
            // generated inside the try block.

            // Example:
            // ArithmeticException is caught here
            // because it is a subclass of Exception.

            System.out.println("Something went wrong");

            // Prints the actual exception details.
            System.out.println(e);

        }

        // ==========================================
        // 3. FINALLY BLOCK
        // ==========================================

        finally {

            // Finally block executes whether an exception
            // occurs or does not occur in the try block
            // (except in certain abnormal JVM termination cases).

            // It is generally used for cleanup operations,
            // such as closing files and database connections.

            System.out.println("Display finally block");
        }

        // This statement executes after try-catch-finally.
        System.out.println("Program completed");
    }
}
/*
1. Output of the above program
Because i = 0, Java tries to perform 18 / 0.

Something went wrong
java.lang.ArithmeticException: / by zero
Display finally block
Program completed
=========================================================================================================
2. Understand execution with examples
Example 1: When an exception occurs

int i = 0;
j = 18 / i;

Execution flow:

try block(18 / 0) Exception occurs
      ||
catch block (Something went wrong)
      ||
finally block (Display finally block)
      ||
Program completed
=============================================================================================================
Example 2: When no exception occurs

Change: int i = 2;
Now 18 / 2 = 9.

Output:
Display try block
Display finally block
Program completed

Notice that the catch block does not execute.
=============================================================================================================
3. What is Try-With-Resources?
Your current program uses normal try-catch-finally. Actual Try-With-Resources is used to automatically close resources such as files,
 streams, and database connections.

Example:


java
try (BufferedReader br =
         new BufferedReader(new FileReader("test.txt"))) {

    // Read data from the file.
    System.out.println(br.readLine());

} catch (Exception e) {

    System.out.println(e);

}

// BufferedReader automatically closes here.
// No need to write br.close() manually.
=============================================================================================================
Important interview points
Concept ===> Explanation
try ===> Contains code that may generate an exception.
catch ===> Handles the exception.
finally ===> Executes whether an exception occurs or not, subject to abnormal JVM termination.
Try-With-Resources ===> Automatically closes resources.
Exception ===> Parent class of many exception types.
ArithmeticException ===> Occurs during invalid arithmetic operations such as integer division by zero.

Remember: finally and Try-With-Resources are different concepts. Try-With-Resources is a special form of try that automatically manages
resources.



*/