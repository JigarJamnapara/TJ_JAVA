/*
 * Java throw Keyword
 *
 * 1. The throw keyword is used to explicitly throw an exception.
 *
 * 2. It is used when we want to create an exception manually
 *    based on a particular condition.
 *
 * 3. Syntax:
 *
 *    throw new ExceptionClass("Exception Message");
 *
 * 4. We can throw both checked and unchecked exceptions.
 *
 * 5. Once the throw statement executes, the normal flow
 *    of the program stops and exception handling begins.
 *
 *
 * Example:
 *
 *    If age is less than 18, throw an IllegalArgumentException.
 *
 */

public class TJ_80_Exception_Throw_keyword {

    public static void main(String[] args) {

        int age = 15;

        System.out.println("Program Started");

        // Check whether the person is eligible to vote
        if (age < 18) {

            // Explicitly throw an exception
            throw new IllegalArgumentException(
                    "Age must be 18 or above to vote"
            );

        }

        System.out.println("You are eligible to vote");

        System.out.println("Program Ended");
    }
}