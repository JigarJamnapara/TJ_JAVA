/*
Example 2: Unchecked Custom Exception
*/

// Custom Unchecked Exception
class InsufficientBalanceException extends RuntimeException {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class TJ_811_Custom_Exception {

    public static void main(String[] args) {

        int balance = 5000;
        int withdrawAmount = 7000;

        try {

            if (withdrawAmount > balance) {

                // Throw custom unchecked exception
                throw new InsufficientBalanceException(
                        "Insufficient bank balance!"
                );

            }

            balance = balance - withdrawAmount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);

        } catch (InsufficientBalanceException e) {

            System.out.println("Error: " + e.getMessage());

        }

        System.out.println("Program Ended");
    }
}

/*
Difference Between Checked and Unchecked Custom Exceptions
Checked Custom Exception ===> Unchecked Custom Exception
Extends Exception===>Extends RuntimeException
Compiler forces handling or declaration ===> Compiler does not force handling
Checked at compile time ===> Occurs during runtime
Example: InvalidAgeException ===> Example: InsufficientBalanceException
======================================================================================================
Important points for interviews
1.Custom exceptions are also called User-Defined Exceptions.
2.Extend Exception to create a checked custom exception.
3.Extend RuntimeException to create an unchecked custom exception.
4.Use super(message) to pass the exception message to the parent class.
5.Use throw to explicitly throw a custom exception.
6.Use try-catch to handle the custom exception.
======================================================================================================
Remember this simple concept:
1.throw → Throws an exception.
2.Exception → Creates a checked custom exception.
3.RuntimeException → Creates an unchecked custom exception.
4.super(message) → Passes the message to the parent exception class.

*/