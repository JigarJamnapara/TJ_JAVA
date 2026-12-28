// Human class
class Human {

    // Private variables (data members)
    // These variables cannot be accessed directly outside this class.
    private int age;
    private String name;

    // Getter method: Used to get/read the value of age.
    public int getAge() {
        return age;
    }

    // Setter method: Used to set/update the value of age.
    public void setAge(int age) {

        // 'this.age' refers to the instance variable.
        // 'age' refers to the local parameter.
        this.age = age;
    }

    // Getter method: Used to get/read the value of name.
    public String getName() {
        return name;
    }

    // Setter method: Used to set/update the value of name.
    public void setName(String name) {

        // Assigning the parameter value to the instance variable.
        this.name = name;
    }
}


// Animal class
class Animal {

    private int age;
    private String name;

    // Constructor:
    // 1. Constructor name must be the same as the class name.
    // 2. Constructor does not have any return type (not even void).
    // 3. Constructor is automatically called when an object is created.
    // 4. Constructor is mainly used to initialize object variables.

    public Animal() {

        System.out.println("In Constructor");

        // Initializing instance variables using constructor.
        age = 15;
        name = "Lion";
    }

    // Getter method to access age.
    public int getAge() {
        return age;
    }

    // Setter method to update age.
    public void setAge(int age) {
        this.age = age;
    }

    // Getter method to access name.
    public String getName() {
        return name;
    }

    // Setter method to update name.
    public void setName(String name) {
        this.name = name;
    }
}


public class TJ_43_Constructor {

    public static void main(String[] args) {

        // Creating Human object.
        // No constructor is explicitly defined in Human class.
        // Java automatically provides a default constructor.
        Human h = new Human();

        // Printing default values:
        // int default value = 0
        // String default value = null
        System.out.println("Name : " + h.getName() + " Age : " + h.getAge());

        // Updating values using setter methods.
        h.setAge(30);
        h.setName("Will Smith");

        // Printing updated values using getter methods.
        System.out.println("Name : " + h.getName() + " Age : " + h.getAge());


        // Creating Animal object.
        // As soon as the object is created, the Animal constructor
        // is automatically called.
        Animal a = new Animal();

        // Constructor initialized:
        // age = 15
        // name = "Lion"
        System.out.println("Name : " + a.getName() + " Age : " + a.getAge());

    }
}

/*
Important concepts to remember
1. What is a Constructor?
A constructor is a special member of a class that is automatically called whenever an object is created.
==============================================================================================================
2. Constructor vs Method
Constructor                                   Method
Name must match class name                    Can have any valid name
No return type                                Has a return type or void
Called automatically during object creation   Called explicitly
Used mainly to initialize objects             Used to perform operations
==============================================================================================================
3. Why does Human have null and 0?

private int age;
private String name;
==============================================================================================================
Java automatically assigns default values to instance variables:

Data type               Default value
int                     0
float                   0.0
double                  0.0
boolean                 false
String                  null
Object reference        null
==============================================================================================================
Remember
 Constructor is automatically called when an object is created, whereas a normal method must be called explicitly.
*/