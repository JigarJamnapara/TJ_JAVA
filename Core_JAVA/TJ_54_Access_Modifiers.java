/*
Below is your code with detailed comments and examples explaining Access Modifiers in Java.
 I have also corrected the errors in your code and explained why they occur.
*/

/*
 * Topic: Access Modifiers in Java
 *
 * Access Modifiers control the visibility and accessibility
 * of classes, variables, methods and constructors.
 *
 * There are 4 types of access modifiers:
 *
 * 1. public
 * 2. private
 * 3. protected
 * 4. default (when no modifier is written)
 *
 * Access modifiers can be used with:
 * - Variables
 * - Methods
 * - Constructors
 * - Classes (top-level classes can be public or default)
 */


// Example 1: Public Access Modifier
public class A {

    // Public variable: Accessible from anywhere
    public int a = 1;
}


// Example 2: Public Access Modifier
class B {

    // Public variable: Accessible from anywhere
    public int b = 2;
}


// Example 3: Default Access Modifier
class C {

    // Default variable: Accessible within the same package
    int c = 3;
}


public class TJ_54_Access_Modifiers {

    public static void main(String[] args) {

        // Creating object of class A
        A obj = new A();

        // Accessing public variable using object
        System.out.println(obj.a);  // Output: 1

        // Creating object of class B
        B obj1 = new B();

        // Accessing public variable
        System.out.println(obj1.b); // Output: 2

        // Creating object of class C
        C obj2 = new C();

        // Accessing default variable
        // Allowed because both classes are in the same package
        System.out.println(obj2.c); // Output: 3

    }
}

/*
But a is a variable, not a method.
=> To access a variable: obj.a
=> To call a method: obj.show()
Also, Java does not allow two public top-level classes in the same source file. Keep A and TJ_54_Access_Modifiers in separate files,
 or remove public from A.
=============================================================================================================================
2. Types of Access Modifiers
Modifier        Same class     Same package      Subclass (other package)   Other package          
public          Yes            Yes               Yes                        Yes
protected       Yes            Yes               Yes                        No*
default         Yes            Yes               No                         No
private         Yes            No                No                         No

*Protected members are accessible in a subclass in another package through inheritance, 
subject to Java's protected-access rules.
*/