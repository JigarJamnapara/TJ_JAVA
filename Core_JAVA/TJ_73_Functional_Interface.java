
// @FunctionalInterface annotation:
// It tells the compiler that this interface must have
// exactly one abstract method.
//
// SAM stands for Single Abstract Method.
// A functional interface can be used with lambda expressions.

@FunctionalInterface
interface A {

    // Single abstract method of interface A.
    // Any concrete class implementing this interface
    // must provide an implementation of this method.
    void show();
}


// Class B implements interface A.
class B implements A {

    // Providing implementation of the show() method.
    @Override
    public void show() {
        System.out.println("In Show");
    }
}


// Main class
public class TJ_73_Functional_Interface {

    public static void main(String[] args) {

        // Creating an Anonymous Inner Class.
        //
        // We are implementing interface A without creating
        // a separate named class.
        //
        // The anonymous class provides implementation
        // of the show() method.

        A a = new A() {

            @Override
            public void show() {
                System.out.println("In show");
            }
        };

        // Calling show() using anonymous class object.
        a.show();


        // Creating an object of class B and assigning it
        // to an interface reference A.
        //
        // This is called upcasting.
        // The reference type is A, but the actual object is B.

        A a1 = new B();

        // Calling show().
        // Java executes the overridden method of class B.
        a1.show();
    }
}
/*
Expected Output
In show
In Show
=======================================================================
Important concepts to understand
1. What is a Functional Interface?
A functional interface is an interface that contains exactly one abstract method (SAM).
Example:
@FunctionalInterface
interface A {
    void show();
}
=======================================================================
2. What is an Anonymous Inner Class?
An anonymous inner class is a class without a name. We create and implement it at 
the same time.

In your code:
A a = new A() {
    public void show() {
        System.out.println("In show");
    }
};
Here, we implement interface A without creating a separate class.
=======================================================================
3. What is Upcasting?
A a1 = new B();
- A is the parent/interface reference type.
- B is the actual object type.
- This is called upcasting.
=======================================================================
4. Difference between Anonymous Inner Class and Normal Class
Anonymous Inner Class===>Normal Class
Does not have a name.===>Has a class name.
Created and implemented together.===>Declared separately.
Useful for one-time implementation.===>Useful for reusable implementations.

Bonus: Same code using Lambda Expression
Because A is a functional interface, we can simplify the anonymous inner class using a 
lambda expression.
--------------------------------------------------------
public class TJ_73_Functional_Interface {
    public static void main(String[] args) {
        // Lambda expression implementation of interface A.
        A a = () -> System.out.println("In show");

        // Calling the show() method.
        a.show();
    }
}
--------------------------------------------------------
Output:
In show
=======================================================================
Remember
 A Functional Interface supports three common implementation approaches:
1. Separate implementation class (class B implements A).
2. Anonymous Inner Class (new A() { ... }).
3. Lambda Expression (() -> ...).
These concepts are important for understanding Java 8 features and modern Java 
programming.

*/