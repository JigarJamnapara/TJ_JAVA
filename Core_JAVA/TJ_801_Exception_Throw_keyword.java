public class TJ_801_Exception_Throw_keyword {

    public static void main(String[] args) {

        int age = 15;

        try {

            if (age < 18) {

                // Manually throwing an exception
                throw new ArithmeticException("Not eligible to vote");

            }

            System.out.println("You are eligible to vote");

        } catch (ArithmeticException e) {

            // Handling the thrown exception
            System.out.println("Exception: " + e.getMessage());

        }

        System.out.println("Program Ended");
    }
}

/*
Expected Output

Exception: Not eligible to vote
Program Ended
====================================================================================================
Important points to remember
Keyword  =====> Purpose
throw =====> Used to explicitly throw an exception.
throws =====> Used in a method declaration to declare possible exceptions.
try =====> Contains code that may cause an exception.
catch =====> Handles an exception.
finally =====> Executes whether an exception occurs or not (with some exceptions).

Interview point:
1. throw is used inside a method or block.
2. throws is used in a method declaration.
3. We can throw only one exception object at a time using a single throw statement.
4. throw is commonly used for custom validation and business logic.

Remember: throw = Actually throwing an exception; throws = Declaring that a method may throw an exception.


*/