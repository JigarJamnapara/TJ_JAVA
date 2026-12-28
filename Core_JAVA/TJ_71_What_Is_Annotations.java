
// Parent class
class A {

    // Method of parent class A.
    // This method displays a message when called.
    public void showTheDataWhichBelongsToThisClass() {
        System.out.println("In A Show");
    }
}

// Child class B inherits properties and methods from class A.
class B extends A {

    // @Override is an annotation in Java.
    // It tells the compiler that this method is intended
    // to override a method from the parent class.
    //
    // The method name, parameters, and compatible return type
    // must match the parent class method.

    @Override
    public void showTheDataWhichBelongsToThisClass() {

        // This implementation belongs to child class B.
        // It overrides the method of parent class A.
        System.out.println("In B Show");
    }
}

// Main class
public class TJ_71_What_Is_Annotations {

    public static void main(String[] args) {

        // Creating an object of child class B.
        B b1 = new B();

        // Calling the overridden method using the child class object.
        // Java executes the method defined in class B.
        b1.showTheDataWhichBelongsToThisClass();
    }
}
/*
 * Expected Output
 * In B Show
 * ==============================================================
 * Important concepts to understand
 * 1. What is an annotation in Java? 
 * An annotation provides metadata (additional information) about Java code. It
 * gives instructions or information to the compiler, tools, or runtime.
 * ==============================================================
 * 2. What is @Override? 
 * @Override tells the compiler that a method is intended to override a method
 * from its parent class or implement a method from an interface.
 * ==============================================================
 * 3. What happens if we remove @Override? 
 * The program will still work because method overriding does not require
 * the @Override annotation. However, using it is recommended because the
 * compiler can detect mistakes.
 * ==============================================================
 * 4. What happens if the method name is incorrect? * 
 * For example: 
 * @Override
 * public void showData() {
 * System.out.println("In B Show");
 * }
 *  
 * The compiler generates an error because showData() does not override a method
 * from the parent class.
 * ==============================================================
 * Common Java annotations
Annotation===>Purpose
@Override===>Checks method overriding.
@Deprecated===>Marks a method or class as outdated.
@SuppressWarnings===>Suppresses specified compiler warnings.
@FunctionalInterface===>Ensures an interface has exactly one abstract method.
==============================================================
Interview question
What is the difference between method overloading and method overriding?
Method Overloading===>Method Overriding
Same method name, different parameters.===>Same method signature in parent and child classes.
Usually happens in the same class.===>Requires inheritance (or interface implementation).
Compile-time polymorphism.===>Runtime polymorphism.

Remember
 @Override is optional, but using it is a good programming practice because it helps 
 catch accidental mistakes during compilation.
 * 
 */