// Single and Multilevel Inheritance in Java

// Parent Class
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child Class - Single Inheritance
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

// Multilevel Inheritance
// Dog is the parent class and Puppy is the child class
class Puppy extends Dog {

    void weep() {
        System.out.println("Puppy is weeping");
    }
}

public class TJ_49_Single_and_Multilevel_Inheritance {

    public static void main(String[] args) {

        /*
         * 1. SINGLE INHERITANCE
         *
         * Single inheritance means one child class
         * inherits properties and methods from one parent class.
         *
         * Example:
         *
         *       Animal
         *          |
         *          v
         *         Dog
         */

        System.out.println("----- Single Inheritance -----");

        Dog d = new Dog();

        d.eat();   // Parent class method
        d.bark();  // Child class method


        /*
         * 2. MULTILEVEL INHERITANCE
         *
         * Multilevel inheritance means a class inherits
         * from another derived class.
         *
         * Example:
         *
         *       Animal
         *          |
         *          v
         *         Dog
         *          |
         *          v
         *        Puppy
         */

        System.out.println("\n----- Multilevel Inheritance -----");

        Puppy p = new Puppy();

        p.eat();   // Animal class method
        p.bark();  // Dog class method
        p.weep();  // Puppy class method

    }
}

/*
----- Single Inheritance -----
Animal is eating
Dog is barking

----- Multilevel Inheritance -----
Animal is eating
Dog is barking
Puppy is weeping

Remember:
=> Single Inheritance: Animal → Dog
=> Multilevel Inheritance: Animal → Dog → Puppy
=> In Java, inheritance is implemented using the extends keyword.

Key Difference:

=> Single Inheritance: One parent → One child.
=> Multilevel Inheritance: Grandparent → Parent → Child.

*/