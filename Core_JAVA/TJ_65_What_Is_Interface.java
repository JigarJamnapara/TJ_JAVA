
/*
 * WHAT IS AN INTERFACE IN JAVA?
 *
 * An interface is a blueprint of a class.
 *
 * It defines what a class must do, but traditionally
 * does not define how the class should do it.
 *
 * Important points:
 *
 * 1. An interface is declared using the interface keyword.
 * 2. We cannot create an object of an interface directly.
 * 3. A class uses the implements keyword to implement an interface.
 * 4. Interface variables are public, static and final by default.
 * 5. Interface abstract methods are public and abstract by default.
 * 6. A class implementing an interface must implement all
 *    its abstract methods, unless that class is abstract.
 */


// Creating an interface
interface A {

    /*
     * INTERFACE VARIABLES
     *
     * Variables declared inside an interface are automatically:
     *
     * public static final
     *
     * Therefore, the below declarations are equivalent:
     *
     * int age = 30;
     * public static final int age = 30;
     *
     * static means we can access the variable using interface name.
     * final means we cannot change its value.
     */

    int age = 30;
    String name = "John";


    /*
     * ABSTRACT METHODS
     *
     * Interface methods are public and abstract by default
     * (unless they are default, static or private methods).
     *
     * These methods do not have a method body.
     *
     * The implementing class must provide their implementation.
     */

    void show();

    void config();
}


// Class B implements interface A.
class B implements A {

    /*
     * IMPLEMENTING INTERFACE METHODS
     *
     * Class B must implement both show() and config()
     * because they are abstract methods of interface A.
     */

    @Override
    public void show() {
        System.out.println("In B show");
    }

    @Override
    public void config() {
        System.out.println("In B config");
    }
}


// Main Class
public class TJ_65_What_Is_Interface {

    public static void main(String[] args) {


        /*
         * EXAMPLE 1: INTERFACE REFERENCE
         *
         * We cannot create an interface object directly.
         *
         * A obj = new A(); // Compilation error
         *
         * But we can create an interface reference
         * and assign an implementing class object to it.
         */

        A obj;

        // B implements interface A.
        obj = new B();


        /*
         * RUNTIME POLYMORPHISM
         *
         * Reference type = A (Interface)
         * Object type    = B (Implementation class)
         *
         * Java executes the overridden methods of class B.
         */

        obj.show();

        obj.config();


        System.out.println("--------------------------");


        /*
         * EXAMPLE 2: ACCESSING INTERFACE VARIABLES
         *
         * Interface variables are static and final by default.
         *
         * Therefore, we can access them directly
         * using the interface name.
         */

        System.out.println("Age: " + A.age);

        System.out.println("Name: " + A.name);


        /*
         * We cannot change interface variables.
         *
         * A.age = 40;       // Compilation error
         * A.name = "David"; // Compilation error
         *
         * Because interface variables are final.
         */
    }
}
/*
Expected output
In B show
In B config
--------------------------
Age: 30
Name: John
=======================================================================
1. Important interface keywords
Keyword	+++ Meaning
interface	+++ Creates an interface
implements	+++ Implements an interface in a class
public	    +++ Accessible from anywhere
static	    +++ Belongs to the interface itself
final	    +++ Value cannot be changed
@Override	+++ Indicates method overriding
========================================================================
2. Interface variables
These two declarations are exactly equivalent:
interface A {
    int age = 30;

    // Internally treated as:
    public static final int age = 30;
}
-------------------------------------------------
Access the variable:
System.out.println(A.age);
-------------------------------------------------
You cannot modify it:
A.age = 40; // Compilation error
========================================================================
3. Interface vs Abstract Class
Feature	        +++ Interface	           +++Abstract Class
Declaration	    +++ interface	           +++abstract class
Object creation	+++ Not directly possible  +++Not directly possible
Variables	    +++ Public static final by default	+++Can have instance and static variables
Abstract methods	+++ Supported	+++ Supported
Concrete methods	+++ Supported	+++ Supported
Constructor	        +++ No	        +++ Yes
Multiple inheritance +++ A class can implement multiple interfaces	+++ A class can extend only one class
============================================================================
4. Important: Multiple Interface Implementation
One of the biggest advantages of interfaces is that a class can implement multiple interfaces.

interface A {
    void show();
}

interface B {
    void config();
}

// Class C implements two interfaces.
class C implements A, B {

    @Override
    public void show() {
        System.out.println("In show");
    }

    @Override
    public void config() {
        System.out.println("In config");
    }
}
Here, class C implements both interfaces A and B.
==========================================================================================
5. Important interview questions
1. Can we create an object of an interface? No.
2. Can an interface have variables? Yes.
3. Are interface variables final by default? Yes.
4. Can an interface have a constructor? No.
5. Can an interface extend another interface? Yes.
6. Can a class implement multiple interfaces? Yes.
7. Can an interface have concrete methods? Yes. Using default, static, and 
    (since Java 9) private methods.
8. Can an abstract class implement an interface without implementing all its 
     methods? Yes.
=================================================================================
Remember for interviews
=> Abstract class = What an object is (common base and shared behavior).
=> Interface = What a class can do (a contract or capability).

For example:
- Car can implement Drivable.
- SmartPhone can implement Camera and MusicPlayer.
- Printer can implement Printable.

=> This is why interfaces are very important in Java, especially in Selenium automation 
frameworks, API testing frameworks, and Spring Boot applications.

*/