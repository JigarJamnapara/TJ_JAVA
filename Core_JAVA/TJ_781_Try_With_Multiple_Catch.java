/*
Example 2: Handling different exceptions separately
To understand both exceptions, execute them in separate try-catch structures.
*/

public class TJ_781_Try_With_Multiple_Catch {

    public static void main(String[] args) {

        // Handling ArithmeticException.
        try {
            int a = 10;
            int b = 0;

            System.out.println(a / b);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e.getMessage());
        }

        // Handling ArrayIndexOutOfBoundsException.
        try {
            int[] numbers = {10, 20, 30};

            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }
}
/*
Expected Output:
Arithmetic Exception: / by zero
Array Exception: Index 5 out of bounds for length 3
Program continues...
==================================================================
Important rules of Multiple Catch Blocks
Rule  ===>	Explanation
Multiple catch ===>	One try block can have multiple catch blocks.
First matching catch ===> Only the first matching catch executes.
Exception class	===> Different catch blocks can handle different exceptions.
Generic catch ===>	Exception can handle other exceptions.
Catch order	===> Specific exceptions must come before general exceptions.
=================================================================================
Important: Correct and incorrect catch order
Correct
try {
    int result = 10 / 0;
}
catch (ArithmeticException e) {
    System.out.println("Arithmetic Exception");
}
catch (Exception e) {
    System.out.println("General Exception");
}
-----------------------------------------------------------------------------
Incorrect
try {
    int result = 10 / 0;
}
catch (Exception e) {
    System.out.println("General Exception");
}
catch (ArithmeticException e) {
    System.out.println("Arithmetic Exception");
}

=================================================================================
Why incorrect? Exception is the parent class of ArithmeticException. The first 
catch block already catches it, so the second catch block becomes unreachable. 
Java generates a compile-time error.
=================================================================================
Interview questions
1. Can we use multiple catch blocks with one try block? Yes.
2. Can one catch block handle multiple exceptions? Yes, using multi-catch (|).
3. Can we write catch(Exception e) before catch(ArithmeticException e)? No.
4. Will all catch blocks execute? No, only the first matching catch block executes.
5. Can we write try without catch? Yes, if it has a finally block or uses try-with-resources.
=================================================================================
Bonus: Multi-catch syntax
try {
    int[] arr = {10, 20};
    System.out.println(arr[5]);
}
catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
    System.out.println("Exception: " + e.getMessage());
}


This allows one catch block to handle multiple unrelated exception types.

Remember
 Always write specific catch blocks first and the general Exception catch block last.

*/