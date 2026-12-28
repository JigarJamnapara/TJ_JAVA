/*
 * Java Exception Hierarchy
 *
 *                         Object
 *                            |
 *                        Throwable
 *                            |
 *                -----------------------
 *                |                     |
 *              Error               Exception
 *                |                     |
 *        ----------------       -----------------------
 *        |              |       |                     |
 * OutOfMemoryError  StackOverflowError  RuntimeException  Checked Exceptions
 *                                      |                 |
 *                              ----------------      ---------------
 *                              |       |      |       |             |
 *                     ArithmeticException |   SQLException  IOException
 *                     NullPointerException |
 *                     ArrayIndexOutOfBoundsException
 *
 *
 * 1. Throwable
 *    - Root class of Java's exception-handling mechanism.
 *    - It has two main subclasses:
 *        a) Error
 *        b) Exception
 *
 * 2. Error
 *    - Represents serious problems generally outside the
 *      application's control.
 *    - Examples:
 *        a) OutOfMemoryError
 *        b) StackOverflowError
 *        c) AssertionError
 *
 * 3. Exception
 *    - Represents conditions that an application may handle.
 *    - It is divided into:
 *        a) Checked Exceptions
 *        b) Unchecked Exceptions
 *
 *    a) RuntimeException (Unchecked Exception)
 *       - Occurs during program execution.
 *       - The compiler does not force us to handle these exceptions.
 *       - Examples:
 *           NullPointerException
 *           ArithmeticException
 *           ArrayIndexOutOfBoundsException
 *
 *    b) Checked Exceptions
 *       - Checked by the compiler at compile time.
 *       - Must be handled using try-catch or declared using throws.
 *       - Examples:
 *           SQLException
 *           IOException
 *
 *    c) Unchecked Exceptions
 *       - RuntimeException and its subclasses.
 *       - Handling is not mandatory.
 *
 */

public class TJ_79_Exception_Hierarchy {

    public static void main(String[] args) {

        System.out.println("Java Exception Hierarchy");

    }
}
/*
Important corrections
Your code  ===> Correct spelling
ArrayInbound  ===> ArrayIndexOutOfBoundsException
NUll pointer  ===> NullPointerException
IOExecption  ===> IOException
Heirarchy  ===> Hierarchy
exeption  ===> Exception

Important concepts to remember
=> Error: Serious problems generally not intended to be handled by application code.
=> Checked Exception: Compiler forces you to handle or declare it.
=> Unchecked Exception: Compiler does not force you to handle it.
=> RuntimeException: Parent class of common unchecked exceptions.
=> SQLException and IOException: Examples of checked exceptions.

=> One important point: ThreadDeath is also an Error, not a subclass of RuntimeException.

Your overall understanding is correct. Just remember that RuntimeException and its subclasses are unchecked, whereas exceptions 
outside RuntimeException (and its subclasses) are generally checked.


*/
