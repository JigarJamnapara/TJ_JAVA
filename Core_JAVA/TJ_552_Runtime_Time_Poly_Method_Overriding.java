/*
Method overriding means a child class provides its own implementation of a method already defined in the parent class.

Example:

*/

class A {

    public void show() {
        System.out.println("In A");
    }
}

class B extends A {

    @Override
    public void show() {
        System.out.println("In B");
    }
}



public class TJ_552_Runtime_Time_Poly_Method_Overriding {
    public static void main(String[] args) {
        
        // Parent reference = Child object
        A obj = new B();

        obj.show();
    }
}
/*
Output:
In B
=============================================================================================
Important points:
1) Same method name and compatible parameters.
2) Inheritance is required.
3) Method overriding is resolved at runtime.
4) Parent class reference can hold a child class object.

6. Difference between Compile-Time and Runtime Polymorphism
Compile-Time                               Runtime
Method Overloading                         Method Overriding
Resolved by compiler                       Resolved at runtime
Inheritance not required                   Inheritance required
Same method name, different parameters     Same method signature (compatible return type)
Static binding (early binding)             Dynamic binding (late binding)
================================================================================================
7. Remember for interviews
Compile-Time Polymorphism

Overloading
Same method name + Different parameters
---------------------------------------------------------------------------
Runtime Polymorphism

Overriding
Parent method + Child implementation
=========================================================================================
Easy trick to remember:
1) Overloading = Same class, different parameters (inheritance is also possible).
2) Overriding = Parent and child classes, same method signature.
3) Polymorphism = One Name, Many Forms.


*/