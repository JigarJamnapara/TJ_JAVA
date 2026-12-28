
class Animal {

    // Instance variables (data members)
    private int age;
    private String name;


    // 1. Default Constructor
    // A constructor without parameters is called a no-argument constructor.
    // It initializes the object with default values defined by us.

    public Animal() {
        age = 15;
        name = "Lion";
    }


    // 2. Parameterized Constructor
    // A constructor that accepts parameters is called a parameterized constructor.
    // Here, we are passing only age.

    public Animal(int age) {

        // this.age refers to the instance variable.
        // age refers to the constructor parameter.
        this.age = age;
    }


    // 3. Parameterized Constructor
    // Here, we are passing only name.
    // We can also initialize age with a fixed value.

    public Animal(String name) {
        this.age = 40;
        this.name = name;
    }


    // 4. Parameterized Constructor
    // Here, we are passing two parameters: int and String.
    // This constructor initializes both instance variables.

    public Animal(int a, String n) {
        this.age = a;
        this.name = n;
    }


    // Getter method: Returns age.
    public int getAge() {
        return age;
    }


    // Setter method: Updates age.
    public void setAge(int age) {
        this.age = age;
    }


    // Getter method: Returns name.
    public String getName() {
        return name;
    }


    // Setter method: Updates name.
    public void setName(String name) {
        this.name = name;
    }
}


public class TJ_44_Default_vs_Parameterized_Constructor {

    public static void main(String[] args) {

        // Example 1: Calling no-argument constructor.
        // Java calls Animal() automatically.
        // age = 15 and name = "Lion"

        Animal a = new Animal();

        System.out.println("Name : " + a.getName() + " Age : " + a.getAge());


        // Example 2: Calling constructor with int parameter.
        // age = 25
        // name is not initialized, so it gets null.

        Animal a1 = new Animal(25);

        // Updating name using setter method.
        a1.setName("Fox");

        System.out.println("Name : " + a1.getName() + " Age : " + a1.getAge());


        // Example 3: Calling constructor with String parameter.
        // name = "Elephant"
        // age = 40 (initialized inside constructor).

        Animal a3 = new Animal("Elephant");

        System.out.println("Name : " + a3.getName() + " Age : " + a3.getAge());


        // Example 4: Calling constructor with two parameters.
        // age = 9
        // name = "Tiger"

        Animal a2 = new Animal(9, "Tiger");

        System.out.println("Name : " + a2.getName() + " Age : " + a2.getAge());

    }
}

/*

1. Types of Constructors
In your example, you have four constructors.

Constructor                        Type                                Example
Animal()                           No-argument constructor             new Animal()
Animal(int age)                    Parameterized                       new Animal(25)
Animal(String name)                Parameterized                       new Animal("Elephant")
Animal(int a, String n)            Parameterized                       new Animal(9, "Tiger")

Important: Technically, Animal() is a no-argument constructor, not a default constructor. 
Java provides a default constructor automatically only when you don't declare any constructor yourself.
================================================================================================================================
2. What is Constructor Overloading?
When a class has multiple constructors with different parameter lists, it is called Constructor Overloading.

Example:

class Animal {

    Animal() {
        System.out.println("No arguments");
    }

    Animal(int age) {
        System.out.println("One int argument");
    }

    Animal(String name) {
        System.out.println("One String argument");
    }

    Animal(int age, String name) {
        System.out.println("Two arguments");
    }
}
All constructors have the same name (Animal), but their parameters are different.

Java automatically identifies which constructor to call based on the arguments passed during object creation.
================================================================================================================================
4. Important Interview Points
==> Constructor name must be the same as the class name.
==> A constructor does not have a return type, not even void.
==> A constructor is automatically called when an object is created.
==> Constructors can be overloaded.
==> Constructors can accept zero, one, or multiple parameters.
==> If you define any constructor yourself, Java does not automatically provide a no-argument default constructor.
==> this keyword refers to the current object.

Remember: Constructor overloading allows us to create objects in different ways by passing different arguments.


*/