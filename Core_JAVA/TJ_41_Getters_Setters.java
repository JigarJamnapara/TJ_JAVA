
class Human
{
    // Private variables
    // We cannot access these variables directly outside this class.
    private String name;
    private int age;


    // Getter method for age
    // A getter is used to READ or return the value of a private variable.
    // Example: obj.abc() returns the age.
    public int abc()
    {
        return age;
    }


    // Setter method for age
    // A setter is used to SET or MODIFY the value of a private variable.
    // Example: obj.Xyz(30) assigns 30 to age.
    public void Xyz(int age){

        // 'this.age' refers to the class variable.
        // 'age' refers to the method parameter.
        this.age = age;
    }


    // Getter method for name
    // Returns the value stored in the private name variable.
    // Example: obj.getName() returns "Johan".
    public String getName()
    {
        return name;
    }


    // Setter method for name
    // Accepts a String value and assigns it to the private name variable.
    // Example: obj.setName("Johan") assigns Johan to name.
    public void setName(String name){

        // this.name = class variable
        // name = method parameter
        this.name = name;
    }

}


public class TJ_41_Getters_Setters {

    public static void main(String[] args){

        // Creating an object of Human class
        Human obj = new Human();


        // Calling setter method to set the name
        obj.setName("Johan");

        // Calling setter method to set the age
        obj.Xyz(30);


        // Calling getter method to get and print the name
        System.out.println(obj.getName());

        // Calling getter method to get and print the age
        System.out.println(obj.abc());

    }

}

/*
Important: Difference between Getter and Setter
Getter                             Setter
Used to get/read data              Used to set/modify data
Usually returns a value            Usually uses void
Does not need a parameter          Usually accepts a parameter
Example: getName()                 Example: setName("Johan")

Remember: Getter = Get data. Setter = Set data. This is the basic concept of encapsulation in Java.

*/