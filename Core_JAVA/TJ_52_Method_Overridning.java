/*
Below is your code with detailed comments and examples explaining Method Overriding in Java.

1. Code with comments and examples
*/


class A {

    // Method of parent class A
    public void show() {
        System.out.println("in A show");
    }

    // Another method of parent class A
    public void config() {
        System.out.println("in A Config");
    }
}

class B extends A {

    // Method Overriding:
    // Child class B provides its own implementation
    // of the show() method inherited from parent class A.

    @Override
    public void show() {
        System.out.println("in B show");
    }

    // Note:
    // We have not overridden config().
    // So, class B will use the config() method
    // inherited from parent class A.
}

public class TJ_52_Method_Overridning {

    public static void main(String[] args) {

        // Example 1: Creating object of child class B
        B obj = new B();

        // Calls show() of class B because it overrides
        // the show() method of parent class A.
        obj.show();

        // Calls config() of class A because
        // class B has not overridden this method.
        obj.config();

    }
}

/*
2. Understand the execution flow
When we create an object of class B:
B obj = new B();
Class B inherits the methods of class A.
However, B overrides the show() method.
====================================================================================
Method inheritance and overriding
Class A (Parent Class)
show() → in A show
config() → in A Config
         ||
       extends
Class B (Child Class)
show() → Overridden method
config() → Inherited from A
====================================================================================
3. Output

in B show
in A Config

Why this output?
=> obj.show() → Executes the show() method of class B because it overrides the parent method.
=> obj.config() → Executes the config() method of class A because class B does not override it.
====================================================================================
4. Another example: Parent class reference and child object
Consider this example:


java
public class Main {
    public static void main(String[] args) {

        A obj = new B();

        obj.show();
        obj.config();
    }
}

Output:
in B show
in A Config

Here:
A obj = new B();

=> Reference variable type is A (Parent).
=> Actual object type is B (Child).
=> Overridden methods are called based on the actual object at runtime.
=> Methods that are not overridden are inherited from the parent class.
=> This is called Runtime Polymorphism (Dynamic Method Dispatch).
====================================================================================
5. Important points to remember
Concept                                          Explanation
Method Overriding                                Child class redefines parent class method.
@Override                                        Annotation that helps verify overriding.
Inheritance                                      Child class can use parent class methods.
Runtime Polymorphism                             Method execution depends on actual object.
super.show()                                     Calls the parent class version of show().

Remember:
1) Same method name.
2) Same parameters.
3) Compatible return type.
4) Inheritance is required.
5) Static methods are hidden, not overridden.
6) @Override is recommended because the compiler checks whether the method actually overrides a parent-class method.

*/