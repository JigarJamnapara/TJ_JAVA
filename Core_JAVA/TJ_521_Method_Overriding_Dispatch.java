/*
Below is your code with detailed comments and examples explaining Method Overriding and Dynamic Method Dispatch in Java.

1. Code with comments and examples
*/


class A {

    // Parent class method
    public void show() {
        System.out.println("in A show");
    }

    // Parent class method
    public void config() {
        System.out.println("in A Config");
    }
}

class B extends A {

    // Method Overriding:
    // Child class B overrides the show() method of parent class A.
    @Override
    public void show() {
        System.out.println("in B show");
    }

    // config() is not overridden.
    // Therefore, class B inherits config() from class A.
}

public class TJ_521_Method_Overriding_Dispatch {

    public static void main(String[] args) {

        // Dynamic Method Dispatch:
        // Parent class reference = Child class object
        A obj = new B();

        // Calls show() of class B because the actual object is B.
        // Method selection happens at runtime.
        obj.show();

        // Calls config() of class A because B has not overridden it.
        obj.config();

    }
}

/*
2. Understand Dynamic Method Dispatch
Look at this statement:

A obj = new B();
Here we have two important things:
1) Reference type: A (Parent class)
2) Object type: B (Child class)

Dynamic Method Dispatch

Parent Reference
A obj
  ||
Refers to
  ||
Child Object
new B()

Method execution
obj.show()    ==> From Class B
obj.config()  ==> From Class A
=====================================================================================================
3. Output
in B show
in A Config

Why?
1) obj.show() → Class B overrides show(), so B's method executes.
2) obj.config() → Class B does not override config(), so the inherited method from A executes.
=====================================================================================================
4. More examples
Example 1: Parent reference with parent object

A obj = new A();

obj.show();
obj.config();
-------------------------------------------------------------------------
Output:
in A show
in A Config
=====================================================================================================
Example 2: Child reference with child object

B obj = new B();

obj.show();
obj.config();
-------------------------------------------------------------------------
Output:

in B show
in A Config
=====================================================================================================
Example 3: Parent reference with child object
A obj = new B();

obj.show();
obj.config();
-------------------------------------------------------------------------
Output:

in B show
in A Config

=====================================================================================================
5. Important rules to remember
Reference and object                            Executed method
A obj = new A()                                 A's show()
B obj = new B()                                 B's show()
A obj = new B()                                 B's show()

Important concepts:
=> Dynamic Method Dispatch happens at runtime.
=> It works with method overriding.
=> Parent class reference can hold a child class object.
=> Overridden instance methods are selected based on the actual object.
=> A parent reference cannot directly access child-specific methods that are not declared in the parent class.

Remember for interviews
=> Dynamic Method Dispatch = Parent class reference + Child class object + Method Overriding.

*/