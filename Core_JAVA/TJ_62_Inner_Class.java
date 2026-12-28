/*
Your code demonstrates two important Java concepts:
1. Non-Static Inner Class
2. Static Nested Class
I've added detailed comments and practical examples to help you understand the difference.
Corrected code with comments
*/

/*
 * INNER CLASS IN JAVA
 *
 * An inner class is a class declared inside another class.
 *
 * Java supports:
 * 1. Non-static Inner Class
 * 2. Static Nested Class
 */


// OUTER CLASS A
class A {

    int age = 25;

    // Normal method of outer class.
    public void show() {
        System.out.println("In show");
    }

    /*
     * NON-STATIC INNER CLASS
     *
     * Class B is declared inside class A.
     *
     * 1. It does not have the static keyword.
     * 2. It belongs to an object of outer class A.
     * 3. We cannot create its object directly.
     * 4. It can access members of the outer class,
     *    including non-static variables and methods.
     */

    class B {

        public void config() {

            System.out.println("In config");

            // Accessing outer class variable.
            System.out.println("Outer class age: " + age);

            // Accessing outer class method.
            show();
        }
    }
}


// OUTER CLASS C
class C {

    int age = 30;

    // Normal method of outer class.
    public void show() {
        System.out.println("In show");
    }

    /*
     * STATIC NESTED CLASS
     *
     * Class D is declared inside class C using static.
     *
     * 1. It has the static keyword.
     * 2. It does not require an object of outer class C.
     * 3. We can create its object using C.D.
     * 4. It cannot directly access non-static members
     *    of outer class C.
     * 5. It can directly access static members of class C.
     */

    static class D {

        public void config() {

            System.out.println("In config");

            /*
             * We cannot directly access:
             * System.out.println(age); // Error
             * show();                  // Error
             *
             * Because age and show() are non-static.
             */

            // To access non-static members, create outer object.
            C obj = new C();

            System.out.println("Outer class age: " + obj.age);
            obj.show();
        }
    }
}


// MAIN CLASS
public class TJ_62_Inner_Class {

    public static void main(String[] args) {

        /*
         * EXAMPLE 1: NON-STATIC INNER CLASS
         *
         * Step 1: Create outer class object.
         * Step 2: Use outer object to create inner class object.
         */

        A a1 = new A();

        // Calling outer class method.
        a1.show();

        // Creating non-static inner class object.
        // Syntax: OuterClass.InnerClass obj = outerObject.new InnerClass();
        A.B b1 = a1.new B();

        // Calling inner class method.
        b1.config();


        System.out.println("--------------------------");


        /*
         * EXAMPLE 2: STATIC NESTED CLASS
         *
         * Step 1: No need to create outer class object
         *         to create static nested class object.
         * Step 2: Use OuterClass.InnerClass syntax.
         */

        C c1 = new C();

        // Calling outer class method.
        c1.show();

        // Creating static nested class object.
        // Syntax: OuterClass.NestedClass obj = new OuterClass.NestedClass();
        C.D d1 = new C.D();

        // Calling static nested class method.
        d1.config();
    }
}
/*
Expected output
In show
In config
Outer class age: 25
In show
--------------------------
In show
In config
Outer class age: 30
In show
======================================================================
Difference between Inner Class and Static Nested Class
Feature	                                 +++ Non-static Inner Class	  +++ Static Nested Class
Keyword	                                 +++ No static	              +++ static
Outer object required?	                 +++ Yes	                  +++ No
Object creation	                         +++ a1.new B()	              +++ new C.D()
Access non-static outer members directly +++ Yes	                  +++ No
Access static outer members directly	 +++ Yes	                  +++ Yes
======================================================================
Remember the object creation syntax
1. Non-static Inner Class
A a1 = new A();
A.B b1 = a1.new B();

Here, we need an outer class object (a1) before creating the inner class object.

2. Static Nested Class
C.D d1 = new C.D();

Here, we don't need an outer class object to create the nested class object.
==============================================================================
Interview practice questions
1. Can a non-static inner class access private variables of an outer class? Yes.
2. Can a static nested class access non-static variables directly? No.
3. Can we create an inner class object without creating an outer class object? 
    Not for a non-static inner class.
4. Can a static nested class contain non-static methods? Yes.
5. Can an inner class have a static method? Yes, in modern Java, an inner class 
    can declare static members.
    
Important: A static nested class is technically different from a non-static inner 
            class, even though both are declared inside another class.
*/