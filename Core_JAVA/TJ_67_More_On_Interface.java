
/*
 * Topic: More on Interface in Java
 *
 * Rules:
 * 1. Class to Class       => extends
 * 2. Class to Interface   => implements
 * 3. Interface to Interface => extends
 *
 * In Java:
 * - An interface can extend another interface.
 * - A class can implement multiple interfaces.
 * - An interface can contain variables and abstract methods.
 * - Interface variables are public, static, and final by default.
 */


// Interface A declaration
interface A {

    // Interface variables are automatically:
    // public static final
    // Therefore, age and name are constants.
    int age = 44;
    String name = "johan";

    // Abstract methods are automatically public and abstract.
    void show();

    void config();
}


// Interface X declaration
interface X {

    // Abstract method
    void run();
}


// Interface Y extends Interface X.
// Interface Y inherits the run() method from X.
//
// Interface to Interface => extends
interface Y extends X {

    // No additional methods are declared here.
    // Y automatically inherits run() from X.
}


// Class B implements two interfaces: A and Y.
//
// Class to Interface => implements
//
// Since Y extends X, implementing Y also requires
// implementing the run() method inherited from X.
class B implements A, Y {

    // Providing implementation of show() from interface A.
    @Override
    public void show() {
        System.out.println("In show");
    }

    // Providing implementation of config() from interface A.
    @Override
    public void config() {
        System.out.println("In config");
    }

    // Providing implementation of run() inherited through Y from X.
    @Override
    public void run() {
        System.out.println("Running...");
    }
}


// Main class
public class TJ_67_More_On_Interface {

    public static void main(String[] args) {

        // Interface A reference pointing to Class B object.
        // We can access only methods declared in A through a1.
        A a1;
        a1 = new B();

        // Calling methods implemented by class B.
        a1.show();
        a1.config();


        // Interface X reference pointing to Class B object.
        // B implements Y, and Y extends X.
        // Therefore, B can also be referenced using X.
        X x1 = new B();

        // Calling run() method through X reference.
        x1.run();


        // Interface variables are static and final by default.
        // Therefore, we can access name directly using interface name.
        System.out.println(A.name);
    }
}
/*
Output
In show
In config
Running...
johan
=============================================================================
Important concepts to remember
1. Relationship between classes and interfaces
Relationship ===>	Keyword	===>Example
Class to Class	===> extends ===>	class B extends A
Class to Interface	===> implements	===> class B implements A
Interface to Interface	===> extends ===>	interface Y extends X
=============================================================================
2. Understanding interface inheritance
Interface X [run() //method]

extends

Interface Y [Inherits run() from X]

implements

Class B [implements A and Y show() · config() · run()]
===============================================================================
3. Why can we write X x1 = new B()?

Because:
- Class B implements interface Y.
- Interface Y extends interface X.
- Therefore, class B indirectly implements interface X.
================================================================================
4. Interface variables
-----------------------------------------------------
interface A {
    int age = 44;
    String name = "johan";
}
-----------------------------------------------------
The compiler treats these variables as:
-----------------------------------------------------
public static final int age = 44;
public static final String name = "johan";
-----------------------------------------------------
So you can access them directly:
System.out.println(A.name);
System.out.println(A.age);


You cannot change their values because they are final.
================================================================================
Interview questions
1. Can a class implement multiple interfaces? Yes.
2. Can an interface extend multiple interfaces? Yes.
3. Can an interface extend a class? No.
4. Can we create an object of an interface? No.
5. If a class implements an interface, must it implement all its abstract methods? 
    Yes, unless the class is abstract.
Remember: Java supports multiple inheritance through interfaces. A class can implement 
          multiple interfaces, even though it cannot extend multiple classes.

*/