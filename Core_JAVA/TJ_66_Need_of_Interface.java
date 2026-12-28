
/*
 * Topic: Need of Interface in Java
 *
 * An interface defines a contract that implementing classes must follow.
 *
 * Here:
 * 1. Computer is an interface.
 * 2. Laptop and Desktop implement the Computer interface.
 * 3. Both classes provide their own implementation of code().
 * 4. Developer depends on the Computer interface instead of a specific class.
 *
 * Main Advantage:
 * We can pass different types of computers (Laptop or Desktop)
 * to the same Developer class without changing its code.
 */

// Interface declaration
interface Computer {

    // Abstract method (public and abstract by default).
    // Every class implementing Computer must provide this method.
    void code();
}


// Laptop class implements the Computer interface.
class Laptop implements Computer {

    // Providing implementation of the code() method.
    @Override
    public void code() {
        System.out.print("Code, Compile, Run");
    }
}


// Desktop class implements the Computer interface.
class Desktop implements Computer {

    // Providing its own implementation of the code() method.
    @Override
    public void code() {
        System.out.print("Code, Compile, Run : Faster");
    }
}


// Developer class works with the Computer interface.
// It does not depend directly on Laptop or Desktop.
class Developer {

    // Accepting Computer as a parameter.
    // We can pass any object whose class implements Computer.
    public void devApp(Computer lap) {

        // Runtime polymorphism:
        // The actual object's code() method will be executed.
        lap.code();
    }
}


// Main class
public class TJ_66_Need_of_Interface {

    public static void main(String[] args) {

        // Interface reference pointing to Laptop object.
        Computer lap = new Laptop();

        // Interface reference pointing to Desktop object.
        Computer desk = new Desktop();


        // Creating Developer object.
        Developer johan = new Developer();

        // Passing Desktop object to devApp().
        // Desktop's code() method will execute.
        johan.devApp(desk);

        System.out.println(); // Move to the next line.

        // Passing Laptop object to the same devApp() method.
        // Laptop's code() method will execute.
        johan.devApp(lap);
    }
}

/*
output
Code, Compile, Run : Faster
Code, Compile, Run
====================================================================
Understanding the Need of Interface
1. Without an interface
The Developer class might need separate methods for different computer types:
public void devApp(Laptop lap) {
    lap.code();
}

public void devApp(Desktop desk) {
    desk.code();
}
This approach becomes difficult to maintain when we add more computer types.
========================================================================
2. With an interface
public void devApp(Computer lap) {
    lap.code();
}
Now the same method accepts Laptop, Desktop, or any other class that implements Computer.
========================================================================
Important Java Concepts
Concept	                    ======>Explanation
interface                   ======>Defines a contract
implements	                ======>Used by a class to implement an interface
@Override	                ======>Indicates that a method is being overridden
Computer lap = new Laptop()	I======>nterface reference with implementation object
devApp(Computer lap)        ======>Supports different Computer implementations
Runtime polymorphism        ======>Method execution depends on the actual object
=========================================================================
=> Remember: The main purpose of an interface is to achieve abstraction, loose coupling, 
and runtime polymorphism. It allows us to write flexible and reusable code.

=> Interview Question: Why do we use an interface instead of directly creating objects 
of Laptop and Desktop inside the Developer class?

=> Answer: To achieve loose coupling. The Developer class depends on the Computer 
interface rather than specific implementations, making the code easier to extend and 
maintain.
*/