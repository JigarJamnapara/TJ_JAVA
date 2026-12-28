
// Types of Errors in Java:
//
// 1. Compile-Time Error
// 2. Runtime Error
// 3. Logical Error


public class TJ_76_What_Is_Exception {

    public static void main(String[] args) {

        // 1. Compile-Time Error:
        // A compile-time error occurs when Java syntax or
        // compile-time rules are violated.
        // The compiler detects the error before the program runs.
        //
        // Example:
        // int a = 10
        // System.out.println(a);
        //
        // Error: Missing semicolon after int a = 10.


        // 2. Runtime Error:
        // A runtime error occurs while the program is executing.
        // The code may compile successfully, but an exception
        // or error occurs during execution.
        //
        // Example:
        // int a = 10;
        // int b = 0;
        // int result = a / b;
        //
        // Error: ArithmeticException (division by zero).


        // 3. Logical Error:
        // A logical error occurs when the program runs successfully,
        // but produces an incorrect result because of wrong logic.
        //
        // Example:
        // int a = 10;
        // int b = 20;
        // int result = a - b;
        //
        // Expected result: 30 (addition)
        // Actual result: -10 (subtraction).
        //
        // There is no compiler error or runtime exception here.
        // The programmer has written incorrect logic.

    }
}
/*
Comparison of three types of errors
Error type ===>	When does it occur?	===> Example
Compile-Time Error===>	During compilation===>	Missing semicolon
Runtime Error===>	During program execution===>	Division by zero
Logical Error===>	When the program produces an incorrect result===>	Using subtraction instead of addition
===================================================================================
Simple examples
1. Compile-Time Error
int a = 10
System.out.println(a);

Compilation Error:- Missing semicolon.
===================================================================================
2. Runtime Error
int a = 10;
int b = 0;
System.out.println(a / b);

Runtime Exception:- ArithmeticException.
===================================================================================
3. Logical Error
int a = 10;
int b = 20;

int result = a - b;  // Wrong logic
System.out.println(result);

Logical Error:- Output is -10, but the expected result for addition is 30.
===================================================================================
Important interview questions
1. What is the difference between compile-time and runtime errors?
2. What is an exception in Java?
3. What is the difference between an exception and an error?
4. What is ArithmeticException?
5. Can a program have logical errors without compilation errors? Yes.

Important note: Runtime errors and exceptions are closely related, but they are not 
exactly the same. Java exceptions are objects that represent exceptional conditions 
during execution. Logical errors are programming mistakes, not Java exceptions.

Remember
 Compile-time errors are detected by the compiler, runtime exceptions occur during 
 execution, and logical errors produce incorrect results even when the program runs 
 successfully.

 */