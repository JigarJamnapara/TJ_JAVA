
// Types of Interfaces in Java:
//
// 1. Normal Interface
// 2. Functional Interface / SAM Interface
// 3. Marker Interface


// 1. Normal Interface
// A normal interface can contain multiple abstract methods.
// A class implementing this interface must provide implementations
// for all its abstract methods (unless the class is abstract).

interface MyInterface {

    void show();

    void display();

    void print();
}


// 2. Functional Interface / SAM Interface
// SAM stands for Single Abstract Method.
// A functional interface contains exactly one abstract method.
// It can also contain default and static methods.
// We can use the @FunctionalInterface annotation to ask the compiler
// to check this rule.

@FunctionalInterface
interface MyFunctionalInterface {

    void execute();
}


// 3. Marker Interface
// A marker interface does not contain any abstract methods.
// It is used to mark a class with special information.
// Example: Serializable and Cloneable are built-in marker interfaces.

interface MyMarkerInterface {

}


// Main class
public class TJ_72_Types_Of_Interface {

    public static void main(String[] args) {

        // This class is currently empty.
        // We will implement and use these interfaces in upcoming examples.

    }
}
/*
Important concepts to remember
Interface type===>Abstract methods===>Purpose
Normal Interface===>Multiple===>Defines multiple method contracts.
Functional Interface(SAM)===>Exactly one===>Supports lambda expressions.
Marker Interface===>Zero===>Marks a class with special information.
========================================================================
Real Java examples
1. Normal Interface
interface Vehicle {
    void start();
    void stop();
}
========================================================================    
2. Functional Interface
@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}
========================================================================
3. Marker Interface
import java.io.Serializable;
class Student implements Serializable {
    int id;
    String name;
}
========================================================================
Important interview questions
1. What is an interface in Java?
2. What is the difference between a normal interface and a functional interface?
3. What does SAM stand for?
4. Can a functional interface have default and static methods? Yes.
5. Can a marker interface contain methods? Traditionally, a marker interface has no 
   methods.
6. Give examples of built-in marker interfaces. Serializable and Cloneable.
Remember
 A functional interface must have exactly one abstract method, but it can have multiple 
 default and static methods.

*/