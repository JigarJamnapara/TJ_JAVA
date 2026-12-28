
/*
    WHY DO WE USE STATIC METHODS IN JAVA?

    1. Static methods belong to the CLASS, not individual objects.
    2. We can call static methods using the class name.
    3. We do not need to create an object to call a static method.
    4. Static methods can directly access only static variables and methods.
    5. Static methods cannot directly access non-static variables and methods.

    IMPORTANT DIFFERENCE:

    Static Method:
        public static void show1() { }

    Non-Static Method:
        public void show() { }

    Example:

    Mobile.show1();  // Calling static method using class name.

    obj1.show();     // Calling non-static method using object.


    HOW TO ACCESS NON-STATIC VARIABLES INSIDE STATIC METHODS?

    We need to pass an object as a parameter.

    Example:

    public static void show1(Mobile obj) {
        System.out.println(obj.brand);
    }

    Here:
    - Mobile = Class name
    - obj = Object reference
    - obj.brand = Accessing instance variable using object
*/


class Mobile {

    // -----------------------------------------
    // INSTANCE VARIABLES
    // -----------------------------------------

    // Each object gets its own separate copy.

    String brand;
    int price;


    // -----------------------------------------
    // STATIC VARIABLE
    // -----------------------------------------

    // Only one shared copy for all Mobile objects.
    // Access using class name: Mobile.name

    static String name;


    // -----------------------------------------
    // NON-STATIC METHOD
    // -----------------------------------------

    // Non-static methods belong to objects.
    // We need an object to call this method.
    //
    // Example:
    // obj1.show();
    // obj2.show();

    public void show() {

        // Directly accessing instance variables.
        // Because show() is a non-static method,
        // it can access instance variables directly.

        System.out.println(
            brand + " : " + price + " : " + name
        );

    }


    // -----------------------------------------
    // STATIC METHOD
    // -----------------------------------------

    // Static methods belong to the class.
    // We can call this method using the class name.
    //
    // Example:
    // Mobile.show1(obj1);
    //
    // IMPORTANT:
    // A static method cannot directly access
    // instance variables because it does not
    // belong to any particular object.

    public static void show1(Mobile obj) {

        // Passing an object as a parameter allows
        // us to access its instance variables.
        //
        // obj.brand = Accessing brand of the object.
        // obj.price = Accessing price of the object.
        // obj.name  = Accessing shared static variable.

        System.out.println(
            obj.brand + " : " + obj.price + " : " + obj.name
        );

    }

}


// -----------------------------------------
// MAIN CLASS
// -----------------------------------------

public class TJ_38_Static_Methods {

    public static void main(String[] args) {


        // -----------------------------------------
        // OBJECT 1
        // -----------------------------------------

        Mobile obj1 = new Mobile();

        obj1.brand = "Apple";
        obj1.price = 150000;

        // Static variable belongs to the class.
        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // OBJECT 2
        // -----------------------------------------

        Mobile obj2 = new Mobile();

        obj2.brand = "Samsung";
        obj2.price = 75000;

        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // UPDATING STATIC VARIABLE
        // -----------------------------------------

        // Changing the static variable using class name.
        // This change is shared by all Mobile objects.

        Mobile.name = "Phone";


        // -----------------------------------------
        // CALLING NON-STATIC METHOD
        // -----------------------------------------

        // We need an object to call a non-static method.

        obj1.show();
        // Output: Apple : 150000 : Phone

        obj2.show();
        // Output: Samsung : 75000 : Phone


        // -----------------------------------------
        // CALLING STATIC METHOD
        // -----------------------------------------

        // Static method can be called using class name.
        // Passing obj1 allows show1() to access
        // obj1's instance variables.

        Mobile.show1(obj1);
        // Output: Apple : 150000 : Phone

    }

}

/*
1. Difference between Static and Non-Static methods
Feature                     Static Method                  Non-Static Method
Belongs to                  Class                          Object
Object required?            No                             Yes
Access static variables     Directly                       Directly
Access instance variables   Through an object              Directly
Calling                     Mobile.show1()                 obj1.show()


4. Remember these five rules
Static variable belongs to the class.
Static method belongs to the class.
Non-static variable belongs to an object.
Non-static methods can directly access both static and non-static members.
Static methods can directly access static members, but need an object reference to access instance members.

*/