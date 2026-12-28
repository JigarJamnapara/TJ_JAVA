
// @FunctionalInterface annotation:
// It tells the compiler that this interface must have
// exactly one abstract method.
// A functional interface is also known as a SAM (Single Abstract Method) interface.

@FunctionalInterface
interface A {

    // Abstract method with two integer parameters.
    // Lambda expression must provide implementation for this method.
    void show(int i, int j);
}


@FunctionalInterface
interface B {

    // Abstract method with one integer parameter.
    void show(int i);
}


// Main class
public class TJ_74_Lambda_Expression {

    public static void main(String[] args) {

        // Lambda Expression:
        // We are providing implementation of interface A
        // without creating a separate implementation class
        // or using an anonymous inner class.
        //
        // (int i, int j) represents two input parameters.
        // -> is called the lambda operator.
        // System.out.println() is the implementation of show().

        A obj = (int i, int j) ->
            System.out.println("In show " + i + j);


        // Lambda Expression for interface B:
        // Since there is only one parameter, we can omit its data type.
        // We can also remove parentheses when there is only one parameter.
        //
        // i -> is a shorter form of (int i) ->.

        B obj1 = i ->
            System.out.println("In show " + i);


        // Calling show() method of interface A.
        // Passing two integer arguments: 4 and 5.
        obj.show(4, 5);


        // Calling show() method of interface B.
        // Passing one integer argument: 4.
        obj1.show(4);
    }
}

/*
Expected Output
In show 45
In show 4
Important: In the first output, i + j is string concatenation because "In show " is 
already a String. Therefore, Java prints 45, not 9.
========================================================================================
If you want addition, write:
System.out.println("In show " + (i + j));
Output:
In show 9
========================================================================================
Lambda Expression Syntax
General syntax:
(parameters) -> expression;
Or:
(parameters) -> {
    // Multiple statements
};
========================================================================================
Different ways to write Lambda Expressions
Lambda syntax	===> Explanation
(int i, int j) ->	===> Two parameters with data types.
(i, j) ->	===>Two parameters without data types.
(int i) ->	===>One parameter with data type.
i ->	===>One parameter without parentheses.
() ->	===>No parameters.
========================================================================================
Important interview questions
1. What is a Lambda Expression?
A lambda expression is a short way to implement the abstract method of a functional 
interface. It was introduced in Java 8.

2. What is the purpose of the -> operator?
It is called the lambda operator. It separates parameters from the method implementation.

3. Can we use Lambda Expressions with normal interfaces?
No, lambda expressions require a functional interface with exactly one abstract method.

4. Can we remove the data type from lambda parameters?
Yes. Java can infer the parameter types from the functional interface method.

Remember
 Lambda expressions reduce boilerplate code and make Java programming shorter, cleaner, 
 and easier to read.

*/