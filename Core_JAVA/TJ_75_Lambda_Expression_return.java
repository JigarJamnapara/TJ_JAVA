
// @FunctionalInterface annotation:
// It tells the compiler that this interface must contain
// exactly one abstract method.
// Such an interface is also called a SAM (Single Abstract Method) interface.

@FunctionalInterface
interface A {
    // Abstract method with two integer parameters.
    // It takes two integers and returns an integer value.
    int add(int i, int j);
}

// Main class
public class TJ_75_Lambda_Expression_return {
    public static void main(String[] args) {

        // 1. Anonymous Inner Class:
        // Creating an object of interface A using an anonymous class.
        // We are providing the implementation of the add() method
        // without creating a separate named implementation class.

        A obj = new A() {
            // Implementing the abstract add() method.
            // Taking two integer values i and j.
            // Returning their sum using the return keyword.
            public int add(int i, int j) {
                return i + j;
            }
        };

        // Calling add() method and passing 4 and 5.
        // The returned value is stored in the result variable.
        int result = obj.add(4, 5);

        // Printing the returned result.
        System.out.println(result);


        // 2. Lambda Expression:
        // Providing implementation of the add() method
        // using a shorter lambda expression.
        //
        // (i, j) represents two input parameters.
        // -> is called the lambda operator.
        // i + j is the expression whose result is returned.
        //
        // Since this is a single expression, we do not need
        // to write the return keyword or curly braces.

        A obj1 = (i, j) -> i + j;

        // Calling add() method using the lambda expression.
        // Passing 4 and 5 as arguments.
        int result1 = obj1.add(4, 5);

        // Printing the returned result.
        System.out.println(result1);
    }
}
/*
Expected Output
9
9
===========================================================================
Understanding both approaches
1. Anonymous Inner Class
A obj = new A() {
    public int add(int i, int j) {
        return i + j;
    }
};
- Creates an anonymous implementation of interface A.
- Uses the return keyword to return the sum.
- Requires more lines of code.
===========================================================================
2. Lambda Expression
A obj1 = (i, j) -> i + j;
- Provides the implementation of the add() method.
- Java automatically understands the parameter types.
- Automatically returns the result of a single expression.
- Requires fewer lines of code.
===========================================================================
Lambda Expression: Two ways to return a value
Method 1: Without return keyword
Use this when you have a single expression.
A obj = (i, j) -> i + j;
===========================================================================
Method 2: With return keyword
Use curly braces when writing multiple statements.
A obj = (i, j) -> {
    int sum = i + j;
    return sum;
};
===========================================================================
Important concepts to remember
Concept	===> Explanation
@FunctionalInterface	===>Ensures exactly one abstract method.
int add(int i, int j)	===>Abstract method that returns an integer.
return i + j	===>Returns the sum of two numbers.
(i, j) -> i + j	===>Lambda expression with automatic return.
{ }	===>Used for a lambda body containing multiple statements.

Remember
 When a lambda expression contains a single expression, Java automatically returns its 
 value if the functional interface method has a return type. When you use curly 
 braces { }, you must explicitly write return for a non-void method.
*/