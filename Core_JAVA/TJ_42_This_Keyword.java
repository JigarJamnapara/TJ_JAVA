
// Example 1: Using this keyword

class Human
{
    private String name;
    private int age;

    // Getter method to return age
    public int getAge()
    {
        return age;
    }

    // Setter method WITH this keyword
    public void setAge(int age){

        // this.age refers to the class variable.
        // age refers to the method parameter.
        //
        // Example:
        // obj.setAge(30);
        // this.age = 30;

        this.age = age;
    }

    // Getter method to return name
    public String getName()
    {
        return name;
    }

    // Setter method WITH this keyword
    public void setName(String name){

        // this.name refers to the class variable.
        // name refers to the method parameter.
        //
        // Example:
        // obj.setName("Johan");
        // this.name = "Johan";

        this.name = name;
    }
}


// Example 2: Without this keyword
// Here, we use different variable names for
// method parameters and class variables.

class Animal
{
    private String name;
    private int age;

    // Getter method to return age
    public int getAge()
    {
        return age;
    }

    // Setter method WITHOUT this keyword
    public void setAge(int a){

        // a is the method parameter.
        // age is the class variable.
        //
        // Example:
        // obj2.setAge(12);
        // age = 12;

        age = a;
    }

    // Getter method to return name
    public String getName()
    {
        return name;
    }

    // Setter method WITHOUT this keyword
    public void setName(String n){

        // n is the method parameter.
        // name is the class variable.
        //
        // Example:
        // obj2.setName("Tiger");
        // name = "Tiger";

        name = n;
    }
}


// Example 3: Without this keyword but with a mistake

class Fruit
{
    private String name;
    private String color;

    // Getter method to return color
    public String getColor()
    {
        return color;
    }

    // Setter method WITHOUT this keyword
    public void setColor(String color){

        // PROBLEM:
        // Both color variables refer to the method parameter.
        // The class variable does not get updated.
        //
        // Example:
        // obj3.setColor("Red");
        // color = color;
        //
        // This assigns the parameter to itself.
        // The class variable remains null.

        color = color;
    }

    // Getter method to return name
    public String getName()
    {
        return name;
    }

    // Setter method WITHOUT this keyword
    public void setName(String name){

        // PROBLEM:
        // Both name variables refer to the method parameter.
        // The class variable does not get updated.

        name = name;
    }
}


public class TJ_42_This_Keyword {

    public static void main(String[] args){

        // Example 1: Human class WITH this keyword
        Human obj = new Human();

        obj.setName("Johan");
        obj.setAge(30);

        System.out.println(obj.getName());
        System.out.println(obj.getAge());


        // Example 2: Animal class WITHOUT this keyword
        // Different parameter names are used (n and a).
        Animal obj2 = new Animal();

        obj2.setName("Tiger");
        obj2.setAge(12);

        System.out.println(obj2.getName());
        System.out.println(obj2.getAge());


        // Example 3: Fruit class WITHOUT this keyword
        // Same parameter names and class variable names.
        // Values will NOT be assigned to class variables.
        Fruit obj3 = new Fruit();

        obj3.setName("Apple");
        obj3.setColor("Red");

        // Both values will print null because
        // the class variables were never updated.
        System.out.println(obj3.getName());  //null
        System.out.println(obj3.getColor()); //null

    }
}
/*
Remember this definition
1. What is the this keyword in Java?
=> The this keyword is a reference variable that refers to the current object of a class.
=> It is commonly used to differentiate instance variables from local variables when both have the same name.

Interview tip: The this keyword is not compulsory in every setter method. It is especially useful when the instance 
variable and method parameter have the same name.


*/