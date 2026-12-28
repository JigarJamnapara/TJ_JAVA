/*
 * NEED OF INHERITANCE IN JAVA
 *
 * Inheritance is used to acquire the properties (variables)
 * and behaviours (methods) of one class into another class.
 *
 * It helps us to achieve:
 *
 * 1. Code Reusability
 *    - We can reuse the existing class properties and methods.
 *
 *    Example:
 *    class Animal {
 *        void eat() {
 *            System.out.println("Eating...");
 *        }
 *    }
 *
 *    class Dog extends Animal {
 *        // Dog can use the eat() method of Animal.
 *    }
 *
 * 2. Reduces Code Duplication
 *    - We don't need to write the same code again and again.
 *
 * 3. Easy Maintenance
 *    - Changes made in the parent class can be inherited
 *      by child classes.
 *
 * 4. Method Overriding
 *    - Child classes can provide their own implementation
 *      of parent class methods.
 *
 *    Example:
 *    class Animal {
 *        void sound() {
 *            System.out.println("Animal makes sound");
 *        }
 *    }
 *
 *    class Dog extends Animal {
 *        void sound() {
 *            System.out.println("Dog barks");
 *        }
 *    }
 *
 * 5. Achieve Runtime Polymorphism
 *    - Inheritance allows method overriding, which helps
 *      achieve runtime polymorphism.
 *
 *
 * REAL-LIFE EXAMPLE:
 *
 *         Animal (Parent Class)
 *                |
 *         ----------------
 *         |              |
 *        Dog            Cat
 *
 * Dog and Cat can reuse common properties and methods
 * from the Animal class.
 */

public class TJ_47_Needs_Of_Inheritance {
    public static void main(String[] args) {

    }
}

/*
Quick Revision:
=> Inheritance: Acquiring properties and methods from another class.
=> Parent Class: The class whose properties are inherited.
=> Child Class: The class that inherits properties.
=> extends: Keyword used to inherit a class in Java.
*/