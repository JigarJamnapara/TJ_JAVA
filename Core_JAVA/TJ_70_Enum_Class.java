
// Enum is a special class in Java.
// It represents a fixed set of constants.
// Each enum constant is an object of the Laptop enum.

enum Laptop {

    // Enum constants with parameterized constructor values.
    // ThinkPad, MacBook, and XPS call the parameterized constructor.
    // Surface calls the no-argument constructor.

    ThinkPad(100), MacBook(95), XPS(80), Surface;

    // Instance variable to store the price of each Laptop object.
    private int price;

    // No-argument constructor.
    // It is called when an enum constant does not pass any argument.
    // In this example, it is called for Surface.
    private Laptop() {
        price = 500;
    }

    // Parameterized constructor.
    // It is called when an enum constant passes an integer value.
    // The 'this' keyword refers to the current enum object.
    private Laptop(int price) {

        // Assigning the constructor parameter to the instance variable.
        this.price = price;

        // name() returns the name of the current enum constant.
        // Prints the name of the enum constant when it is initialized.
        System.out.println("In Laptop " + this.name());
    }

    // Getter method:
    // Returns the price of the current Laptop object.
    public int getPrice() {
        return price;
    }

    // Setter method:
    // Updates the price of the current Laptop object.
    public void setPrice(int price) {
        this.price = price;
    }
}


// Main class
public class TJ_70_Enum_Class {

    public static void main(String[] args) {

        // Assigning the MacBook enum constant to lap1.
        // Enum constants are objects, so we can call their methods.
        Laptop lap1 = Laptop.MacBook;

        // Calling getPrice() to retrieve the MacBook price.
        System.out.println(lap1 + " : " + lap1.getPrice());

        // values() returns an array of all enum constants.
        // For-each loop iterates through each Laptop object.
        for (Laptop lap : Laptop.values()) {

            // Printing the Laptop name and its price.
            System.out.println(lap + " : " + lap.getPrice());
        }
    }
}
/*
Expected Output
In Laptop ThinkPad
In Laptop MacBook
In Laptop XPS
MacBook : 95
ThinkPad : 100
MacBook : 95
XPS : 80
Surface : 500
============================================================================
Important concepts to understand
1. Can enum have constructors?
Yes. An enum can have constructors, but they cannot be public or protected. They are 
private by default.
============================================================================
2. Can enum have multiple constructors?
Yes. An enum can have overloaded constructors, such as:
- No-argument constructor.
- Parameterized constructor.
============================================================================
3. Why does Surface have a price of 500?
Because Surface does not pass any argument, so Java calls the no-argument constructor:
private Laptop() {
    price = 500;
}
============================================================================
4. Why does the constructor print before the main output?
Enum constants are initialized when the enum class is initialized. During initialization,
 their constructors execute in declaration order.
============================================================================
5. Can we create an enum object using new?
No. We cannot create enum objects manually using the new keyword. Java creates enum 
constants automatically.
============================================================================
Constructor execution flow
Enum constant ===>	Constructor called	===>Price
ThinkPad(100)===> Parameterized	 ===>100
MacBook(95)	===> Parameterized	 ===>95
XPS(80)	 ===> Parameterized ===>80
Surface	 ===> No-argument	 ===>500

Remember
 An enum in Java can have instance variables, constructors, methods, and 
 getters/setters, just like a regular class. The main difference is that enum 
 objects are predefined constants.

*/