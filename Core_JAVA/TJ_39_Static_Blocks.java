
/*
    WHAT IS A STATIC BLOCK IN JAVA?

    1. Static block is used to initialize static variables.
    2. Static block executes only ONCE when the class is initialized.
    3. Static block executes before the constructor.
    4. Static block executes even before the main() method
       when the class is initialized.
    5. We do not need to create an object to execute a static block.

    SYNTAX:

    static {
        // Code to execute during class initialization
    }

    EXAMPLE:

    static {
        name = "Phone";
        System.out.println("In static block");
    }

    IMPORTANT:
    Static Block = Class Initialization
    Constructor = Object Initialization
*/


class Mobile {

    // -----------------------------------------
    // INSTANCE VARIABLES
    // -----------------------------------------

    // Every object gets its own separate copy.

    String brand;
    int price;


    // -----------------------------------------
    // STATIC VARIABLE
    // -----------------------------------------

    // Only one shared copy for all objects.
    // It belongs to the Mobile class.

    static String name;


    // -----------------------------------------
    // STATIC BLOCK
    // -----------------------------------------

    // Static block executes when the Mobile class
    // is initialized by the JVM.
    //
    // It executes only ONCE per class initialization.
    //
    // Example:
    // name = "Phone";
    //
    // We can initialize static variables here.
    // Static block executes before the constructor.

    static {

        name = "Phone";

        System.out.println("In static block");

    }


    // -----------------------------------------
    // CONSTRUCTOR
    // -----------------------------------------

    // Constructor executes whenever we create
    // a new object using the new keyword.
    //
    // Example:
    // Mobile obj1 = new Mobile();
    //
    // Constructor executes for obj1.
    //
    // Mobile obj2 = new Mobile();
    //
    // Constructor executes again for obj2.

    public Mobile() {

        // Initializing instance variables.
        brand = "";
        price = 200;

        // Initializing static variable.
        // This changes the shared variable for all objects.
        name = "Phone";

        System.out.println("In Constructor");

    }


    // -----------------------------------------
    // NON-STATIC METHOD
    // -----------------------------------------

    // This method displays object details.

    public void show() {

        System.out.println(
            brand + " : " + price + " : " + name
        );

    }

}


// -----------------------------------------
// MAIN CLASS
// -----------------------------------------

public class TJ_39_Static_Blocks {

    public static void main(String[] args)
            throws ClassNotFoundException {


        // -----------------------------------------
        // OBJECT 1 CREATION
        // -----------------------------------------

        // When Mobile class is initialized for the first time:
        // 1. Static block executes.
        // 2. Constructor executes.
        //
        // Output:
        // In static block
        // In Constructor

        Mobile obj1 = new Mobile();

        obj1.brand = "Apple";
        obj1.price = 150000;

        // Updating static variable using class name.
        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // OBJECT 2 CREATION
        // -----------------------------------------

        // Static block does NOT execute again.
        // Constructor executes again because
        // we are creating another object.

        Mobile obj2 = new Mobile();

        // Output:
        // In Constructor


        // -----------------------------------------
        // CLASS.forName() METHOD
        // -----------------------------------------

        // Class.forName() loads and initializes
        // the specified class.
        //
        // Syntax:
        // Class.forName("ClassName");
        //
        // IMPORTANT:
        // If Mobile class has already been initialized,
        // its static block will NOT execute again.
        //
        // If the class had not been initialized earlier,
        // its static block would execute here.

        Class.forName("Mobile");

    }

}

/*
1. Difference between Static Block and Constructor
Static Block                                      Constructor
Belongs to class initialization                   Belongs to object initialization
Executes once per class initialization            Executes every time an object is created
Executes before constructor                       Executes after static initialization
Used to initialize static data                    Used to initialize object data
No name required                                  Same name as class

4. What is Class.forName()?
Class.forName() is a Java method used to load and initialize a class dynamically using its name.

Example:
java
Class.forName("Mobile");


It loads the Mobile class if it hasn't been loaded.
It initializes the class if it hasn't already been initialized.
During initialization, its static block executes.
If the class is already initialized, the static block does not execute again.
*/