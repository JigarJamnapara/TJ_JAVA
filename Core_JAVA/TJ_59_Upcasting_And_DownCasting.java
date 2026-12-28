
/*
 * TOPIC: Upcasting and Downcasting in Java
 *
 * 1. Upcasting:
 *    Converting a child class reference into a parent class reference.
 *
 *    Example:
 *    A objA = new B();
 *
 *    Here, B is the child class and A is the parent class.
 *    A reference can point to a B object.
 *
 * 2. Downcasting:
 *    Converting a parent class reference back into a child class reference.
 *
 *    Example:
 *    B objB = (B) objA;
 *
 *    Here, we explicitly cast the parent reference into
 *    a child class reference.
 *
 * 3. Method Overriding:
 *    When a child class provides its own implementation
 *    of a parent class method.
 */

// Parent class
class A {

    void display() {
        System.out.println("Class A");
    }
}

// Child class extends Parent class A
class B extends A {

    // Method Overriding
    // Child class provides its own implementation of display()
    void display() {
        System.out.println("Class B");
    }
}

public class TJ_59_Upcasting_And_DownCasting {

    public static void main(String[] args) {

        // ==========================================
        // 1. Primitive Downcasting
        // ==========================================

        double d = 10.5;

        // Downcasting: Converting a larger data type
        // into a smaller data type (double to int).
        // Explicit casting is required.
        // Example: 10.5 becomes 10 (decimal part is lost).
        int i = (int) d;

        System.out.println("Double value: " + d);
        System.out.println("Integer value after downcasting: " + i);


        // ==========================================
        // 2. Object Upcasting
        // ==========================================

        // Upcasting: Child class object B is referred
        // to by Parent class reference A.
        //
        // Example:
        // A objA = new B();
        //
        // A = Parent class
        // B = Child class
        //
        // Upcasting happens automatically.
        A objA = new B();

        // Calls B's display() method instead of A's display()
        // because of Method Overriding and Runtime Polymorphism.
        objA.display();


        // ==========================================
        // 3. Object Downcasting
        // ==========================================

        // Downcasting: Converting Parent class reference
        // back into Child class reference.
        //
        // Example:
        // B objB = (B) objA;
        //
        // Explicit casting is required.
        // This is safe because objA actually refers to
        // an object of class B.
        B objB = (B) objA;

        // Calls B's display() method.
        objB.display();

    }
}
/*
Expected Output
Double value: 10.5
Integer value after downcasting: 10
Class B
Class B
=====================================================================
Understanding the difference
1. Primitive Type Casting
Downcasting: double → int
10.5 (double) => 10 (int)

Explicit casting is required. The decimal portion is lost.
=====================================================================
2. Object Upcasting and Downcasting
Class A (Parent) Parent class reference  ===> Class B (Child) Child class object

Upcasting
A objA = new B();
Child object → Parent reference. Automatic casting.

Downcasting
B objB = (B) objA;
Parent reference → Child reference. Explicit casting.
=====================================================================
Important interview points
Feature	  +++ Upcasting	            +++ Downcasting
Direction +++ Child → Parent	    +++ Parent → Child
Casting   +++ Automatic	            +++ Explicit
Syntax    +++ A obj = new B();	    +++ B obj = (B) objA;
Safety    +++ Generally safe	    +++ Can cause ClassCastException
Purpose   +++ Runtime polymorphism	+++ Access child-specific features

=====================================================================
Important
Downcasting safety example
If you write:
-------------------------------------------------
A objA = new A();
B objB = (B) objA; // ClassCastException

This causes ClassCastException because the actual object is A, not B.
Use instanceof to check before downcasting:
------------------------------------------------
if (objA instanceof B) {
    B objB = (B) objA;
    objB.display();
}
======================================================================
Remember:
- Upcasting = Child object referred to by Parent reference.
- Downcasting = Parent reference converted back to Child reference.
- Primitive casting and object casting are two different concepts in Java.
*/