/*
 * Java Exception Ducking using throws Keyword
 *
 * 1. Exception Ducking means passing the responsibility of
 *    handling an exception to the calling method.
 *
 * 2. We use the throws keyword to declare exceptions in
 *    a method declaration.
 *
 * 3. The calling method is responsible for handling the
 *    exception using try-catch or declaring it further
 *    using throws.
 *
 * 4. Syntax:
 *
 *    returnType methodName() throws ExceptionClass {
 *
 *        // Code that may cause an exception
 *
 *    }
 *
 * 5. The throws keyword does not handle the exception.
 *    It only declares that a method may throw an exception.
 *
 *
 * Example:
 *
 *    A method reads data from a file.
 *    FileReader may throw FileNotFoundException.
 *
 *    Instead of handling the exception inside the method,
 *    we declare it using throws.
 *
 *    The main() method handles the exception using try-catch.
 *
 */

import java.io.FileReader;
import java.io.IOException;

public class TJ_82_Ducking_Exception_Useing_throws {

    // Step 1: Declare the exception using throws
    static void readFile() throws IOException {

        // FileReader may throw IOException
        FileReader file = new FileReader("test.txt");

        System.out.println("File opened successfully");

        // Close the file
        file.close();
    }

    public static void main(String[] args) {

        System.out.println("Program Started");

        try {

            // Step 2: Call the method that declares throws
            readFile();

        } catch (IOException e) {

            // Step 3: Handle the exception in the calling method
            System.out.println("Exception: " + e.getMessage());

        }

        System.out.println("Program Ended");
    }
}
/*
Expected Output (If test.txt Does Not Exist)

Program Started
Exception: test.txt (The system cannot find the file specified)
Program Ended


*/