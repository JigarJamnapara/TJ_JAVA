/*
Here is the complete Java code with comments and a working example of Multiple Inheritance.

Java does not support multiple inheritance through classes, but it supports multiple inheritance through interfaces.
*/

// Multiple Inheritance in Java

// First Parent Interface
interface Father {

    void fatherProperty();

}

// Second Parent Interface
interface Mother {

    void motherProperty();

}

// Child Class implements both interfaces
class Child implements Father, Mother {

    // Implementing Father interface method
    public void fatherProperty() {
        System.out.println("Father has a Car");
    }

    // Implementing Mother interface method
    public void motherProperty() {
        System.out.println("Mother has a House");
    }

    void childProperty() {
        System.out.println("Child has a Bike");
    }
}

public class TJ_50_Multiple_Inheritance {

    public static void main(String[] args) {

        /*
         * MULTIPLE INHERITANCE
         *
         * Multiple inheritance means one child class
         * inherits properties and methods from multiple parents.
         *
         * Java does not support multiple inheritance using classes.
         * But Java supports multiple inheritance using interfaces.
         *
         * Example:
         *
         *       Father       Mother
         *           \         /
         *            \       /
         *              Child
         *
         * Here, Child implements both Father and Mother interfaces.
         */

        System.out.println("----- Multiple Inheritance -----");

        Child c = new Child();

        c.fatherProperty();  // Father interface method
        c.motherProperty();  // Mother interface method
        c.childProperty();   // Child class method

    }
}

/*
----- Multiple Inheritance -----
Father has a Car
Mother has a House
Child has a Bike
===================================================================
Important Points
=> Multiple inheritance means one child inherits from multiple parents.
=> Java does not support multiple inheritance using classes.
=> Java supports multiple inheritance using interfaces.
=> The implements keyword is used to implement multiple interfaces.
=> A class can implement more than one interface.
===================================================================
Syntax:
java
class Child implements Father, Mother {
    // Implementation
}
Remember: extends is used for class inheritance, whereas implements is used for implementing interfaces.
*/