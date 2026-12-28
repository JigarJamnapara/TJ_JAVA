
/*
 * ANONYMOUS INNER CLASS IN JAVA
 *
 * An anonymous inner class is a class without a name.
 *
 * It is used when we need to override a method or provide
 * an implementation for a class/interface only once.
 *
 * We don't need to create a separate named child class.
 */


// Parent Class
class A {

    // Normal method of parent class.
    public void show() {
        System.out.println("In A show");
    }
}


// Child Class
// B inherits the properties and methods of class A.
class B extends A {

    // Method Overriding:
    // Providing a new implementation of the parent show() method.
    @Override
    public void show() {
        System.out.println("In B show");
    }
}


// Main Class
public class TJ_63_Anonymous_Inner_Class {

    public static void main(String[] args) {

        /*
         * EXAMPLE 1: RUNTIME POLYMORPHISM
         *
         * Parent reference = Child object
         *
         * A is the reference type.
         * B is the actual object type.
         *
         * Although the reference is of type A,
         * Java executes the show() method of class B.
         *
         * This is called Runtime Polymorphism.
         */

        A a1 = new B();

        // Calls B's overridden show() method.
        a1.show();


        System.out.println("--------------------------");


        /*
         * EXAMPLE 2: ANONYMOUS INNER CLASS
         *
         * Here, we are creating an anonymous subclass of A.
         *
         * We don't create a separate class like:
         *
         * class C extends A {
         *     public void show() {
         *         System.out.println("In anonymous inner class show");
         *     }
         * }
         *
         * Instead, we directly override show() while creating
         * the object of A using an anonymous class.
         *
         * The anonymous class has no class name.
         */

        A a2 = new A() {

            // Overriding the show() method of class A.
            @Override
            public void show() {
                System.out.println("In anonymous inner class show");
            }
        };

        // Calls the anonymous class's overridden show() method.
        a2.show();
    }
}
/*
Expected output
In B show
--------------------------
In anonymous inner class show
==================================================================
Understand the difference
1. Normal Inheritance with Method Overriding
A a1 = new B();
a1.show();

- A = Parent class.
- B = Child class.
- B overrides the show() method.
- Java executes B's method at runtime.

==================================================================
2. Anonymous Inner Class
A a2 = new A() {
    @Override
    public void show() {
        System.out.println("In anonymous inner class show");
    }
};

- Creates an anonymous subclass of A.
- No separate class name is required.
- Overrides the show() method immediately.
- Useful for one-time implementations.

==============================================================================
Difference between both approaches
Feature	                ====> Normal Inheritance ====> Anonymous Inner Class
Class name	            ====> Yes	             ====>No
Uses extends	        ====> Yes, in class declaration	====>Implicitly extends A
Method overriding	    ====> Yes	                    ====>Yes
Reusability	            ====> Easy to reuse	            ====>Mainly one-time use
Separate class required	====> Yes	                    ====>No

=========================================================================
Remember this simple rule:
- If you want to reuse a class multiple times, create a named class.
- If you need a one-time implementation, an anonymous inner class can be useful.

*/