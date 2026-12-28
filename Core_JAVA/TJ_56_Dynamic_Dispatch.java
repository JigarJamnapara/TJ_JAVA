/*
Below is your Java code with detailed comments and examples explaining 
Dynamic Method Dispatch (Runtime Polymorphism).
*/
/*
 * Dynamic Method Dispatch:
 *
 * 1. Dynamic Method Dispatch is a process in which a parent class
 *    reference variable refers to a child class object.
 *
 * 2. The overridden method is called at runtime based on the actual
 *    object, not the reference variable type.
 *
 * 3. It is also known as Runtime Polymorphism.
 *
 * Syntax:
 * ParentClass reference = new ChildClass();
 *
 * Example:
 * A obj = new B();
 *
 * Here:
 * A = Reference type (Parent class)
 * B = Object type (Child class)
 *
 * When obj.show() is called, Java executes the show() method
 * of class B because the actual object is B.
 */

// Parent class
class A {

    public void show() {

        // Parent class show() method
        System.out.println("in A Show");
    }
}

// Child class B inherits class A
class B extends A {

    // Method Overriding:
    // Child class B provides its own implementation of show()
    public void show() {

        System.out.println("in B Show");
    }
}

// Child class C inherits class A
class C extends A {

    // Method Overriding:
    // Child class C provides its own implementation of show()
    public void show() {

        System.out.println("in C Show");
    }
}

public class TJ_56_Dynamic_Dispatch {

    public static void main(String[] args) {

        // ------------------------------------------------
        // 1. Normal Object Creation
        // ------------------------------------------------

        // Reference type = B
        // Object type = B
        B obj = new B();

        // Calls show() method of class B
        obj.show();

        // Output:
        // in B Show


        // ------------------------------------------------
        // 2. Dynamic Method Dispatch
        // ------------------------------------------------

        // Parent class reference holds child class B object.
        // Reference type = A
        // Object type = B
        A obj1 = new B();

        // At runtime, Java checks the actual object (B).
        // Therefore, show() method of class B is executed.
        obj1.show();

        // Output:
        // in B Show


        // Parent class reference now holds child class C object.
        // Reference type = A
        // Object type = C
        obj1 = new C();

        // At runtime, Java checks the actual object (C).
        // Therefore, show() method of class C is executed.
        obj1.show();

        // Output:
        // in C Show
    }
}
/*
Output
in B Show
in B Show
in C Show
=================================================================================
Understanding Dynamic Method Dispatch
Statement	        Reference Type	Object Type	 Executed Method
B obj = new B();	B	                 B	     B.show()
A obj1 = new B();	A	                 B	     B.show()
obj1 = new C();	    A	    	         C       C.show()
==============================================================================
Important concepts to remember
1. Reference type vs Object type
A obj1 = new B();

- Reference type: A
- Object type: B
- Executed method: B.show()
==============================================================================
2. Runtime decision
Java decides which overridden method to execute at runtime based on the actual 
object.
==============================================================================
3. Parent reference can hold different child objects
A obj = new B();
obj.show();  // in B Show

obj = new C();
obj.show();  // in C Show
==============================================================================
4. Important interview point

1) Dynamic Method Dispatch works with overridden instance methods. It does not apply to 
static methods, constructors, or fields in the same way.

Interview tip :- Dynamic Method Dispatch is the mechanism by which a call to an 
overridden method is resolved at runtime rather than compile time.

*/