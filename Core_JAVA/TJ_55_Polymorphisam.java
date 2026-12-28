/*
1. What is Polymorphism?
=> Polymorphism means One Name, Many Forms.
=> In Java, polymorphism allows the same method name or reference to behave differently in different situations.

There are two types of polymorphism:
=> Compile-Time Polymorphism (Method Overloading)
=> Runtime Polymorphism (Method Overriding)

2. Code with comments and examples
*/

/*
 * Topic: Polymorphism in Java
 *
 * Polymorphism means One Name, Many Forms.
 *
 * There are two types of Polymorphism:
 *
 * 1. Compile-Time Polymorphism
 *    - Achieved using Method Overloading.
 *    - Method name is same but parameters are different.
 *    - Method call is resolved by the compiler.
 *
 * 2. Runtime Polymorphism
 *    - Achieved using Method Overriding.
 *    - Child class provides its own implementation
 *      of the parent class method.
 *    - Method call is resolved at runtime.
 */


// Example 1: Compile-Time Polymorphism
// Method Overloading

class Calculator {

    // Method with two parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Same method name but three parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Same method name but different parameter types
    public double add(double a, double b) {
        return a + b;
    }
}


// Example 2: Runtime Polymorphism
// Method Overriding

class A {

    public void show() {
        System.out.println("Show method of A");
    }
}

class B extends A {

    // Overriding parent class method
    @Override
    public void show() {
        System.out.println("Show method of B");
    }
}


public class TJ_55_Polymorphisam {

    public static void main(String[] args) {

        // --------------------------------
        // Compile-Time Polymorphism
        // --------------------------------

        Calculator obj = new Calculator();

        // Calls add(int, int)
        System.out.println(obj.add(10, 20));

        // Calls add(int, int, int)
        System.out.println(obj.add(10, 20, 30));

        // Calls add(double, double)
        System.out.println(obj.add(10.5, 20.5));


        // --------------------------------
        // Runtime Polymorphism
        // --------------------------------

        // Parent class reference = Child class object
        A obj1 = new B();

        // Calls show() of class B at runtime
        obj1.show();

    }
}

/*
3. Output

30
60
31.0
Show method of B

*/