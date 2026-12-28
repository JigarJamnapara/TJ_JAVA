
/*
 * ABSTRACT CLASS:
 * An abstract class is declared using the abstract keyword.
 *
 * 1. We cannot create an object of an abstract class directly.
 * 2. It can contain abstract and non-abstract methods.
 * 3. Abstract methods do not have a method body.
 * 4. A child class must implement all inherited abstract methods
 *    or the child class must also be declared abstract.
 */

// Parent Abstract Class
abstract class Car {

    // Abstract method: No method body.
    // Every concrete child class must provide its implementation.
    public abstract void playMusic();

    // Abstract method: Child class must implement this method.
    public abstract void fly();

    // Normal (Concrete) method: Already has a method body.
    // Child classes can directly use or override this method.
    public void drive() {
        System.out.println("Car is driving .....");
    }
}


// Intermediate Abstract Class
abstract class WegonR extends Car {

    // Implementing the abstract playMusic() method of Car.
    @Override
    public void playMusic() {
        System.out.println("WegonR is playing music.....");
    }

    // Overriding the parent class drive() method.
    @Override
    public void drive() {
        System.out.println("WegonR is driving .....");
    }

    /*
     * We have NOT implemented fly().
     *
     * Therefore, WegonR must remain an abstract class.
     */
}


// Concrete Class
// A concrete class must implement all remaining abstract methods.
class UpdatedWegonR extends WegonR {

    // Overriding drive() method of WegonR.
    @Override
    public void drive() {
        System.out.println("UpdatedWegonR is driving .....");
    }

    // Implementing the remaining abstract fly() method.
    @Override
    public void fly() {
        System.out.println("UpdatedWegonR is flying.....");
    }

    // Overriding playMusic() method again.
    @Override
    public void playMusic() {
        System.out.println("UpdatedWegonR is playing music.....");
    }
}


// Another Parent Abstract Class
abstract class Bike {

    // Abstract method.
    public abstract void fly();

    // Abstract method.
    public abstract void playMusic();

    // Concrete method.
    public void drive() {
        System.out.println("Bike is driving.....");
    }
}


// Intermediate Abstract Class
abstract class Pulsar extends Bike {

    // Implementing abstract playMusic() method.
    @Override
    public void playMusic() {
        System.out.println("Pulsar is playing music.....");
    }

    // Overriding concrete drive() method.
    @Override
    public void drive() {
        System.out.println("Pulsar is driving.....");
    }

    /*
     * fly() is still not implemented.
     * Therefore, Pulsar must remain abstract.
     */
}


// Main Class
public class TJ_61_Abstract_keyWord {

    public static void main(String[] args) {

        /*
         * RUNTIME POLYMORPHISM:
         *
         * Parent reference = Child object
         *
         * Car is an abstract class, so we cannot write:
         * Car car = new Car(); // Compilation error
         *
         * UpdatedWegonR is a concrete class, so we can
         * create its object and store it in a Car reference.
         */

        Car car = new UpdatedWegonR();

        // Calls UpdatedWegonR's overridden drive() method.
        car.drive();

        // Calls UpdatedWegonR's overridden playMusic() method.
        car.playMusic();

        // Calls UpdatedWegonR's fly() implementation.
        car.fly();


        System.out.println("---------------------------");


        /*
         * ANONYMOUS INNER CLASS:
         *
         * Pulsar is an abstract class.
         * We cannot directly create its object.
         *
         * Here, we create an anonymous subclass of Pulsar
         * and implement its remaining abstract fly() method.
         *
         * This is useful when we need a one-time implementation
         * without creating a separate named child class.
         */

        Bike bike = new Pulsar() {

            // Implementing the remaining abstract fly() method.
            @Override
            public void fly() {
                System.out.println("Pulsar is flying.....");
            }
        };

        // Calls Pulsar's overridden drive() method.
        bike.drive();

        // Calls Pulsar's implemented playMusic() method.
        bike.playMusic();

        // Calls the anonymous class's fly() implementation.
        bike.fly();
    }
}
/*
Expected output
UpdatedWegonR is driving .....
UpdatedWegonR is playing music.....
UpdatedWegonR is flying.....
---------------------------
Pulsar is driving.....
Pulsar is playing music.....
Pulsar is flying.....
===================================================================
Important Java concepts explained
1. Abstract class vs Concrete class
Abstract class	               +++ Concrete class
Declared using abstract	       +++ No abstract keyword
Cannot create object directly  +++ Can create object
Can have abstract methods      +++ Must implement inherited abstract methods
Can have normal methods	       +++ Can have normal methods
======================================================================
2. Why is WegonR abstract?
Car contains two abstract methods:
- playMusic()
- fly()
=> WegonR implements only playMusic(). It does not implement fly().
Therefore, WegonR must be abstract.
====================================================================== 
3. Why is UpdatedWegonR concrete?
It implements all remaining abstract methods:
- playMusic()
- fly()
Therefore, we can create its object.
======================================================================
4. What is Runtime Polymorphism?
Car car = new UpdatedWegonR();
car.drive();

Here:
- Reference type = Car
- Object type = UpdatedWegonR
- Executed method = UpdatedWegonR.drive()
Java decides which overridden method to execute at runtime based on the actual object.
======================================================================
5. What is an Anonymous Inner Class?
Bike bike = new Pulsar() {
    @Override
    public void fly() {
        System.out.println("Pulsar is flying.....");
    }
};
Here, we create a subclass of Pulsar without giving that subclass a name.
======================================================================
Remember these 5 interview points
1. An abstract class cannot be instantiated directly.
2. An abstract class can have constructors, variables, abstract methods and concrete methods.
3. If a child class does not implement all abstract methods, it must also be abstract.
4. Abstract methods must be overridden by a concrete subclass.
5. An abstract class reference can refer to an object of its concrete child class.
Practice question: Can an abstract class have zero abstract methods?

Answer: Yes. An abstract class can contain only concrete methods and still be declared abstract.

*/