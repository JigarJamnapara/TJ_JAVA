/*
 * Java Custom Exception
 *
 * 1. A Custom Exception is a user-defined exception.
 *
 * 2. Java provides built-in exceptions such as:
 *      - ArithmeticException
 *      - NullPointerException
 *      - IOException
 *
 * 3. Sometimes built-in exceptions are not sufficient
 *    for our application-specific requirements.
 *
 * 4. In that situation, we can create our own exception class.
 *
 * 5. To create a Custom Exception:
 *
 *    Checked Custom Exception:
 *       - Extend Exception class.
 *
 *    Unchecked Custom Exception:
 *       - Extend RuntimeException class.
 *
 * 6. We can use the throw keyword to throw our custom exception.
 *
 *
 * Syntax:
 *
 *    class MyException extends Exception {
 *
 *        MyException(String message) {
 *            super(message);
 *        }
 *    }
 *
 *
 * Example:
 *
 *    If a person is below 18 years old, throw a custom exception
 *    called InvalidAgeException.
 *
 */

// Step 1: Create a Custom Checked Exception class
class InvalidAgeException extends Exception {

    // Constructor to pass the exception message
    InvalidAgeException(String message) {

        // Pass the message to the parent Exception class
        super(message);
    }
}

public class TJ_81_Custom_Exception {

    public static void main(String[] args) {

        int age = 15;

        try {

            // Step 2: Check the age condition
            if (age < 18) {

                // Step 3: Throw our custom exception
                throw new InvalidAgeException(
                        "Age must be 18 or above"
                );

            }

            System.out.println("You are eligible to vote");

        } catch (InvalidAgeException e) {

            // Step 4: Handle the custom exception
            System.out.println("Custom Exception: " + e.getMessage());

        }

        System.out.println("Program Ended");
    }
}

/*
Expected Output

Custom Exception: Age must be 18 or above
Program Ended


*/