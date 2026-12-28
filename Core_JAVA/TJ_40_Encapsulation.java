
// Example 1: Without Encapsulation
// Variables are declared public by default (package-private here).
// We can directly access and modify them from another class.

class Human
{
    int age;
    String name;
}


// Example 2: Encapsulation using private variables and getters
// private variables cannot be accessed directly outside the class.
// Getter methods are used to read the private variables.

class Animal
{
    private int age = 20;
    private String name = "Tiger";

    // Getter method to return age
    public int getAge(){
        return age;
    }

    // Getter method to return name
    public String getName(){
        return name;
    }
}


// Example 3: Encapsulation using getters and setters
// Variables are private, so they cannot be accessed directly.
// Getter methods read the values.
// Setter methods assign values.

class Fruit
{
    private int kilogram;
    private String name;

    // Getter: returns kilogram
    public int getKilogram(){
        return kilogram;
    }

    // Getter: returns name
    public String getName(){
        return name;
    }

    // Setter: assigns 10 to kilogram
    public int setKilogram(){
        return kilogram = 10;
    }

    // Setter: assigns Apple to name
    public String setName(){
        return name = "Apple";
    }
}


// Example 4: Proper Encapsulation using parameterized setters
// Private variables protect the data.
// Getter methods read the data.
// Setter methods modify the data using parameters.

class Car
{
    private int kilogram;
    private String name;

    // Getter method
    public int getKilogram(){
        return kilogram;
    }

    // Getter method
    public String getName(){
        return name;
    }

    // Setter method with parameter
    public void setKilogram(int k){
        kilogram = k;
    }

    // Setter method with parameter
    public void setName(String s){
        name = s;
    }
}


public class TJ_40_Encapsulation
{
    public static void main(String[] args){

        // Example 1: Direct access (without encapsulation)
        Human h = new Human();
        h.age = 30;
        h.name = "Johan";
        System.out.println(h.name);
        System.out.println(h.age);

        // Example 2: Accessing private variables using getters
        Animal a = new Animal();
        System.out.println(a.getName());
        System.out.println(a.getAge());


        // Example 3: Setting values using setter methods
        Fruit f = new Fruit();
        // Initially, default values are null and 0
        System.out.println(f.getName());
        System.out.println(f.getKilogram());

        // Assigning values using setters
        f.setName();
        f.setKilogram();

        System.out.println(f.getName());
        System.out.println(f.getKilogram());


        // Example 4: Setting values using parameterized setters
        Car c = new Car();
        // Calling setter methods with arguments
        c.setName("Swift");
        c.setKilogram(1500);

        // Getting values using getter methods
        System.out.println(c.getName());
        System.out.println(c.getKilogram());
    }
}

/*
Understanding the four examples
Class                      Concept                           Explanation
Human                      No encapsulation                  Direct access to variables
Animal                     Getter methods                    Read private variables
Fruit                      Getters and setters               Read and modify private variables
Car                        Proper encapsulation              Use parameterized setters and getters

Important concepts to remember
1. What is private?
It restricts direct access to variables outside their class.
Example:
private int age = 20;

You cannot directly write:
a.age; // Error
============================================================================================
2. What is a Getter?
A getter is used to retrieve the value of a private variable.
public int getAge(){
    return age;
}
Example:
System.out.println(a.getAge());
============================================================================================
3. What is a Setter?
A setter is used to modify the value of a private variable.
public void setAge(int a){
    age = a;
}
Example:
a.setAge(25);
============================================================================================
4. What is this keyword?
this refers to the current object.

public void setAge(int age){
    this.age = age;
}
this.age = instance variable.
age = method parameter.
============================================================================================
Remember this definition for interviews:
Encapsulation in Java is the process of wrapping data (variables) and methods into a single unit (class) 
and restricting direct access to data using private access modifiers. We access and modify private data using 
public getter and setter methods.


*/