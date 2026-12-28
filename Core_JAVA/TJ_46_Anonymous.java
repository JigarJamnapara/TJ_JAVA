class A {

    // Constructor: Called automatically when an object is created
    public A() {
        System.out.println("Object Created");
    }

    // Method of class A
    public void show() {
        System.out.println("in A show");
    }

}

public class TJ_46_Anonymous {
    public static void main(String[] args) {

        // Normal Object: Object is created and stored in a reference variable
        A obj1 = new A();
        obj1.show(); // Calling show() using object reference

        // Anonymous Object: Object is created without storing it in a reference variable
        new A(); // Only constructor will be called

        // Anonymous Object: Creating an object and directly calling its method
        new A().show(); // Constructor and show() method will be called

        // Another Anonymous Object
        new A().show(); // Creates a new object and calls show() again

    }
}

/*
Difference between Normal and Anonymous Object
1. Normal Object
A obj1 = new A();
obj1.show();

=>Object is stored in a reference variable (obj1).
=> We can reuse the same object multiple times.
=============================================================================================
2. Anonymous Object
new A();
new A().show();

=> Object is created without a reference variable.
=> Generally used when we need an object only once.
=> new A() calls the constructor.
=> new A().show() calls the constructor first, then the show() method.
=============================================================================================
*/