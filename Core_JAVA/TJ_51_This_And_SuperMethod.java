/*
Below is your code with detailed comments and examples explaining the use of this() and super() constructors in Java.

1. Code with comments and examples
*/


class A {

    // Default constructor of class A
    public A() {
        super(); // Calls the Object class constructor
        System.out.println("Constructor A Class");
    }

    // Parameterized constructor of class A
    public A(int n) {
        this(); // Calls the default constructor of class A
        System.out.println("int A in");
    }
}

class B extends A {

    // Default constructor of class B
    public B() {
        super(5); // Calls parameterized constructor of parent class A
        System.out.println("Constructor B Class");
    }

    // Parameterized constructor of class B
    public B(int n) {
        super(n); // Calls parameterized constructor of parent class A
        System.out.println("int B in");
    }
}

public class TJ_51_This_And_SuperMethod {

    public static void main(String[] args) {

        // Example 1: Calling default constructor of B
        B obj = new B();

        /*
         * OUTPUT:
         *
         * Constructor A Class
         * int A in
         * Constructor B Class
         */

        // Example 2: Calling parameterized constructor of B
        // B objB1 = new B(5);

        /*
         * OUTPUT:
         *
         * Constructor A Class
         * int A in
         * int B in
         */

        // Example 3:
        // B objB2 = new B(7);
        // Same output as Example 2.

    }
}

/*
2. Understand the execution flow
Example 1: B obj = new B();
Constructor execution flow
B() constructor
    ||
Calls super(5)
    ||
A(int n) constructor
    ||
Calls this()
    ||
A() constructor
    ||
Calls super() → Object constructor
    ||
Print: Constructor A Class
    ||
Print: int A in
    ||
Print: Constructor B Class
=============================================================================================
Final output:
Constructor A Class
int A in
Constructor B Class

=============================================================================================
3. Example 2: B objB1 = new B(5);
Execution flow:
1) B(int n) executes.
2) super(n) calls A(int n).
3) this() calls A().
4) A() prints Constructor A Class.
5) A(int n) prints int A in.
6) B(int n) prints int B in.
=============================================================================================
Output:
Constructor A Class
int A in
int B in
=============================================================================================
4. Difference between this() and super()
this()                                                super()
Calls another constructor of the same class.          Calls the constructor of the parent class.
Used for constructor chaining within the same class.  Used to access parent class constructor.
Example: this();                                      Example: super(5);
=============================================================================================
5. Important Java rules
1) this() and super() must be the first statement inside a constructor.
2) We cannot use both this() and super() in the same constructor.
3) this() calls the constructor of the current class.
4) super() calls the constructor of the immediate parent class.
5) If we don't write super() or this() explicitly, Java automatically inserts super() (provided an accessible no-argument parent 
    constructor exists).

Remember:
this() = Same class constructor.
super() = Parent class constructor.

*/