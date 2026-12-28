/*
Your code demonstrates the Java Object class, toString(), equals(), and == operators.

Every Java class directly or indirectly inherits from the Object class if it does not extend another class.
1. Java code with detailed comments and examples
*/


/*
 * Java Object Class:
 *
 * 1. Object is the root (parent) class of all Java classes.
 * 2. Every Java class directly or indirectly inherits from Object.
 * 3. If we do not extend any class, Java automatically extends Object.
 *
 * Important methods of Object class:
 *
 * 1. toString()  --> Returns a string representation of an object.
 * 2. equals()    --> Compares objects for equality.
 * 3. hashCode()  --> Returns the hash code of an object.
 * 4. getClass()  --> Returns the runtime class of an object.
 *
 * Example:
 * class Laptop {
 *     // Internally: class Laptop extends Object
 * }
 */

// ------------------------------------------------
// 1. Laptop Class
// ------------------------------------------------

class Laptop {

    int price;
    String model;

    // No toString() method is overridden here.
    // Therefore, Laptop uses the inherited toString()
    // method from the Object class.
}


// ------------------------------------------------
// 2. Camera Class
// ------------------------------------------------

class Camera {

    int price;
    String model;

    // Method Overriding:
    // We override the toString() method of Object class.
    //
    // Original Object class toString() returns a string
    // containing the class name and hash-code representation.
    //
    // Here, we provide our own implementation.

    public String toString() {

        return "Hello Java World";
    }
}


// ------------------------------------------------
// 3. Main Class
// ------------------------------------------------

public class TJ_58_Object_Class {

    public static void main(String[] args) {

        // ----------------------------------------
        // 1. Laptop Object Creation
        // ----------------------------------------

        Laptop obj = new Laptop();

        obj.price = 50000;
        obj.model = "HP";

        // When we print an object directly,
        // Java internally calls its toString() method.
        //
        // Example:
        // System.out.println(obj);
        // Internally works like:
        // System.out.println(obj.toString());
        //
        // Laptop has not overridden toString().
        // Therefore, Object class toString() is called.
        //
        // Output format:
        // Laptop@someHexadecimalValue

        System.out.println(obj);


        // Explicitly calling toString() method.
        // This also calls the inherited Object class method.

        System.out.println(obj.toString());


        // Accessing object instance variables.

        System.out.println("Price: " + obj.price);
        System.out.println("Model: " + obj.model);


        // ----------------------------------------
        // 2. Comparing Two Laptop Objects
        // ----------------------------------------

        Laptop obj2 = new Laptop();

        obj2.price = 50000;
        obj2.model = "HP";


        // == operator:
        // Compares object references (memory identity).
        //
        // obj and obj2 are two different objects.
        // Therefore, result is false.

        boolean result = obj == obj2;

        System.out.println("Are both objects equal? " + result);


        // equals() method:
        // Object class equals() compares object references
        // by default, just like ==.
        //
        // Laptop has not overridden equals().
        // Therefore, result1 is also false.
        //
        // Note:
        // If we override equals(), we can compare object
        // contents instead of references.

        boolean result1 = obj.equals(obj2);

        System.out.println("Are both objects equal? " + result1);


        // ----------------------------------------
        // 3. Camera Object Creation
        // ----------------------------------------

        Camera obj1 = new Camera();

        obj1.price = 30000;
        obj1.model = "Canon";


        // Printing an object directly.
        // Java internally calls obj1.toString().
        //
        // Camera has overridden toString().
        // Therefore, Camera's own toString() method executes.
        //
        // Output:
        // Hello Java World

        System.out.println(obj1);


        // Explicitly calling the overridden toString() method.

        System.out.println(obj1.toString());


        // Accessing Camera object instance variables.

        System.out.println("Price: " + obj1.price);
        System.out.println("Model: " + obj1.model);
    }
}
/*
2. Expected output
Laptop@<hashcode>
Laptop@<hashcode>
Price: 50000
Model: HP
Are both objects equal? false
Are both objects equal? false
Hello Java World
Hello Java World
Price: 30000
Model: Canon
============================================================================
3. Understanding important concepts
A. toString() method
The toString() method belongs to the Object class.
Without overriding toString():
-------------------------------------------------------
class Laptop {
    int price = 50000;
    String model = "HP";
}
-------------------------------------------------------
Output format:
Laptop@someHashCode
======================================================================
After overriding toString():
-------------------------------------------------------
class Camera {
    public String toString() {
        return "Hello Java World";
    }
}
-------------------------------------------------------
Output:
Hello Java World

B. Difference between == and equals()
== operator	                                        equals() method
Operator	                                        Method
Compares object references	                        Compares references by default
Cannot be overridden	                            Can be overridden
Checks whether references identify the same object	Can be customized to compare object contents

Example:
Laptop obj = new Laptop();
Laptop obj2 = new Laptop();

System.out.println(obj == obj2);       // false
System.out.println(obj.equals(obj2));  // false

Why both are false?
=> Because two separate objects are created in memory, and the default equals() 
implementation of Object compares references.
=====================================================================
C. How to compare object contents using equals()
If you want to compare Laptop objects based on price and model, 
you can override equals().
-------------------------------------------------------
import java.util.Objects;
class Laptop {
    int price;
    String model;

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Laptop))
            return false;

        Laptop other = (Laptop) obj;

        return price == other.price &&
               Objects.equals(model, other.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, model);
    }
}
Laptop obj = new Laptop();
obj.price = 50000;
obj.model = "HP";

Laptop obj2 = new Laptop();
obj2.price = 50000;
obj2.model = "HP";

System.out.println(obj == obj2);       // false
System.out.println(obj.equals(obj2));  // true

Important: Whenever you override equals(), you should also override hashCode() to 
maintain the Java equality contract.
=====================================================================
4. Quick interview revision
Concept	            Explanation
Object class	    Root class of Java
toString()	        String representation of object
equals()	        Checks equality
hashCode()	        Returns object's hash code
getClass()	        Returns runtime class information
==	                Compares object references

Remember for interviews
1. Every Java class inherits from the Object class directly or indirectly.
2. System.out.println(obj) internally calls obj.toString().
3. Default equals() compares references, not object data.
4. We can override toString() and equals() according to our requirements.
5. If we override equals(), we should also override hashCode().
*/