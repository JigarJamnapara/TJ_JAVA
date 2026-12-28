public class TJ_821_Ducking_Exception_Useing_throws {

    // Method 3: Declares the exception
    static void method3() throws Exception {

        int result = 10 / 0;

    }

    // Method 2: Passes exception responsibility to method1
    static void method2() throws Exception {

        method3();

    }

    // Method 1: Passes exception responsibility to main()
    static void method1() throws Exception {

        method2();

    }

    public static void main(String[] args) {

        try {

            // main() takes responsibility for handling the exception
            method1();

        } catch (Exception e) {

            System.out.println("Exception Handled: " + e);

        }

        System.out.println("Program Ended");
    }
}

/*
Expected Output:

Exception Handled: java.lang.ArithmeticException: / by zero
Program Ended
===========================================================================================
Difference Between throw and throws
throw ===> throws
Used to explicitly throw an exception. ===> Used to declare an exception.
Used inside a method or block. ===> Used in a method declaration.
Followed by an exception object. ===> Followed by exception class names.
Throws one exception object at a time. ===> Can declare multiple exception types.
Example: throw new IOException(); ===> Example: void read() throws IOException
============================================================================================
Important Interview Points
1.Exception Ducking is also known as Exception Propagation.
2.throws does not handle an exception; it declares it.
3.The calling method can handle the exception using try-catch.
4.The calling method can also propagate it further using throws.
5.Checked exceptions must be handled or declared.
6.Unchecked exceptions do not require mandatory handling or declaration.
============================================================================================
Remember:
1.try-catch → Handle the exception.
2.throw → Explicitly throw the exception.
3.throws → Declare and pass exception-handling responsibility to the caller.
4.Exception Propagation → Exception moves up the call stack until it is handled.
*/