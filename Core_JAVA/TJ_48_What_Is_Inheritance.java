/*
Here is your code with detailed comments and examples explaining Inheritance in Java, including parent class, child class, 
code reusability, and the extends keyword.

I have also corrected a few method calls in your code (sub() and division()).
*/

/*
 * INHERITANCE IN JAVA
 *
 * Inheritance is a mechanism in Java where one class (Child Class)
 * acquires the properties (variables) and methods of another class
 * (Parent Class).
 *
 * KEY POINTS:
 *
 * 1. Parent Class (Superclass):
 *    - The class whose properties and methods are inherited.
 *    - Example: Calc
 *
 * 2. Child Class (Subclass):
 *    - The class that inherits properties and methods from another class.
 *    - Example: Calc2
 *
 * 3. extends Keyword:
 *    - Used to achieve inheritance in Java.
 *    - Example: class Calc2 extends Calc
 *
 * 4. Code Reusability:
 *    - We can reuse the methods of the parent class in the child class.
 *    - No need to write the same code again.
 *
 *
 * EXAMPLE:
 *
 *       Calc (Parent Class)
 *          |
 *          | extends
 *          |
 *       Calc2 (Child Class)
 *
 * Calc contains:
 * - add()
 * - sub()
 *
 * Calc2 contains:
 * - multi()
 * - division()
 * - add() and sub() (inherited from Calc)
 *
 * IMPORTANT:
 * When we create an object of Calc2, we can access both:
 * 1. Parent class methods (add and sub).
 * 2. Child class methods (multi and division).
 */

class Calc {

    // Parent class method: Addition
    public int add(int a, int b) {
        return a + b;
    }

    // Parent class method: Subtraction
    public int sub(int a, int b) {
        return a - b;
    }

}

// Calc2 inherits the properties and methods of Calc
class Calc2 extends Calc {

    // Child class method: Multiplication
    public int multi(int n1, int n2) {
        return n1 * n2;
    }

    // Child class method: Division
    public double division(double a, double b) {
        return a / b;
    }

}

public class TJ_48_What_Is_Inheritance {

    public static void main(String[] args) {

        // ---------------------------------
        // USING PARENT CLASS (Calc)
        // ---------------------------------

        // Creating object of Calc class
        Calc obj1 = new Calc();

        // Calling add() method of Calc class
        int add = obj1.add(5, 2);

        System.out.println("Using Calc class");
        System.out.println("Two value Additions: " + add);


        // Creating another object of Calc class
        Calc obj2 = new Calc();

        // Calling sub() method of Calc class
        int sub = obj2.sub(5, 2);

        System.out.println("Using Calc class");
        System.out.println("Two value Subtraction: " + sub);


        // ---------------------------------
        // USING CHILD CLASS (Calc2)
        // ---------------------------------

        // Creating object of Calc2 class
        // Calc2 inherits add() and sub() from Calc
        Calc2 obj3 = new Calc2();

        // Calling inherited add() method from parent class
        int add1 = obj3.add(5, 2);

        System.out.println("Using Calc2 class");
        System.out.println("Two value Additions: " + add1);


        // Creating another object of Calc2 class
        Calc2 obj4 = new Calc2();

        // Calling inherited sub() method from parent class
        int sub2 = obj4.sub(5, 2);

        System.out.println("Using Calc2 class");
        System.out.println("Two value Subtraction: " + sub2);


        // Creating object of Calc2 class
        Calc2 obj5 = new Calc2();

        // Calling division() method of child class
        double division = obj5.division(5, 2);

        System.out.println("Using Calc2 class");
        System.out.println("Two value Division: " + division);


        // Creating object of Calc2 class
        Calc2 obj6 = new Calc2();

        // Calling multi() method of child class
        int multi = obj6.multi(5, 2);

        System.out.println("Using Calc2 class");
        System.out.println("Two value Multiply: " + multi);

    }
}

/*
Important points to remember
Class                        Methods                Description
Calc                         add(), sub()           Parent class methods
Calc2                        multi(), division()    Child class methods
Calc2                        extends Calc           All four methods

Inherits parent methods and has its own methods

Remember
 Inheritance = Code Reusability

A child class can reuse the accessible properties and methods of its parent class without rewriting the same code.
*/