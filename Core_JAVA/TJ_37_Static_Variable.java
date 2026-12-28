
/*
    WHY DO WE USE STATIC VARIABLES IN JAVA?

    1. Static variables belong to the CLASS, not individual objects.
    2. Only ONE copy of a static variable is created.
    3. All objects share the same static variable.
    4. We can access static variables using the class name.
    5. Static variables are useful when all objects need to share common data.

    Example:

    Mobile obj1 = new Mobile();
    Mobile obj2 = new Mobile();

    obj1.brand = "Apple";
    obj2.brand = "Samsung";

    Here:
    - brand is an instance variable.
    - Every object has its own brand.

    static String name = "SmartPhone";

    Here:
    - name is a static variable.
    - Both objects share the same name.

    IMPORTANT:
    Static variable = Class variable
    Non-static variable = Instance variable
*/


class Mobile {

    // -----------------------------------------
    // INSTANCE VARIABLES
    // -----------------------------------------

    // Every object gets its own separate copy of brand.
    // Example:
    // obj1.brand = "Apple"
    // obj2.brand = "Samsung"

    String brand;

    // Every object gets its own separate copy of price.
    // Example:
    // obj1.price = 150000
    // obj2.price = 75000

    int price;


    // -----------------------------------------
    // STATIC VARIABLE
    // -----------------------------------------

    // Static variable belongs to the Mobile class.
    // Only ONE shared copy is maintained for all objects.
    //
    // Example:
    // obj1.name = "SmartPhone"
    // obj2.name = "Phone"
    //
    // Changing name through one object affects all objects.
    //
    // Recommended way to access:
    // Mobile.name = "UltraSmartPhone";

    static String name;


    // -----------------------------------------
    // INSTANCE METHOD
    // -----------------------------------------

    // show() is a non-static method.
    // It displays instance variables and static variables.

    public void show() {

        System.out.println(
            brand + " : " + price + " : " + name
        );

    }

}


// -----------------------------------------
// MAIN CLASS
// -----------------------------------------

public class TJ_37_Static_Variable {

    public static void main(String[] args) {


        // -----------------------------------------
        // OBJECT 1
        // -----------------------------------------

        Mobile obj1 = new Mobile();

        obj1.brand = "Apple";
        obj1.price = 150000;

        // Accessing static variable using object.
        // It is possible but not recommended.
        obj1.name = "SmartPhone";

        // Recommended: Access static variable using class name.
        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // OBJECT 2
        // -----------------------------------------

        Mobile obj2 = new Mobile();

        obj2.brand = "Samsung";
        obj2.price = 75000;

        obj2.name = "SmartPhone";

        // Updating shared static variable.
        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // CHANGING STATIC VARIABLE
        // -----------------------------------------

        // Here we change the static variable using obj1.
        // Because name is static, this change is shared
        // by all Mobile objects.

        obj1.name = "Phone";


        // Displaying object details.
        obj1.show();
        obj2.show();


        // -----------------------------------------
        // OBJECT 3
        // -----------------------------------------

        Mobile obj3 = new Mobile();

        obj3.brand = "OPPO";
        obj3.price = 15000;

        obj3.name = "SmartPhone";
        Mobile.name = "UltraSmartPhone";


        // -----------------------------------------
        // OBJECT 4
        // -----------------------------------------

        Mobile obj4 = new Mobile();

        obj4.brand = "VIVO";
        obj4.price = 20000;

        obj4.name = "SmartPhone";
        Mobile.name = "UltraSmartPhone";


        // Displaying object details.
        obj3.show();
        obj4.show();

    }
}

/*
1. Static variable vs Instance variable
Instance variable                   Static variable
Belongs to object                   Belongs to class
Separate copy for each object       One shared copy
Created as part of each object      One class-level copy
Access using object                 Prefer class name
Example: brand, price               Example: name

Remember this simple formula:
Instance variable = Individual data
Example: Brand and Price.
Static variable = Common data
Example: Mobile category, company name.

*/