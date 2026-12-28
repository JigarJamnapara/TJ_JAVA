
// Main class of the Java program
public class TJ_882_Runable_VS_Threads {

    // Main method: execution of the program starts here
    public static void main(String[] args) {

        // Creating a Runnable object using a Lambda Expression
        // Lambda expression provides a shorter way to implement the Runnable interface
        // Runnable is a Functional Interface because it has only one abstract method (run)

        Runnable obj1 = () -> {

            // Loop executes 100 times
            for(int i = 1; i <= 100; i++) {

                // Prints a message from Thread A
                System.out.println("Hello Class A");

                try {
                    // Pauses the execution of the current thread for 10 milliseconds
                    // During this time, another thread may get CPU time
                    Thread.sleep(10);

                } catch (InterruptedException e) {

                    // Handles the exception if the thread is interrupted
                    e.printStackTrace();
                }
            }
        };


        // Creating another Runnable object using a Lambda Expression
        // This Runnable object defines the task performed by Thread B
        Runnable obj2 = () -> {

            // Loop executes 100 times
            for(int i = 1; i <= 100; i++) {

                // Prints a message from Thread B
                System.out.println("Hello Class B");

                try {
                    // Pauses the execution of the current thread for 10 milliseconds
                    // During this time, another thread may get CPU time
                    Thread.sleep(10);

                } catch (InterruptedException e) {

                    // Handles the exception if the thread is interrupted
                    e.printStackTrace();
                }
            }
        };


        // Creating Thread t1 and passing obj1 to its constructor
        // Thread class will execute the task defined inside obj1
        Thread t1 = new Thread(obj1);

        // Creating Thread t2 and passing obj2 to its constructor
        // Thread class will execute the task defined inside obj2
        Thread t2 = new Thread(obj2);


        // start() starts Thread t1 and internally invokes obj1's run() method
        t1.start();

        // start() starts Thread t2 and internally invokes obj2's run() method
        t2.start();


        // Both threads execute concurrently
        // The output order is not fixed because of thread scheduling
    }
}
/*
Important concepts to remember
1. Lambda Expression :- A Lambda Expression is a shorter way to write the implementation of a Functional Interface.

Traditional approach:

java
Runnable obj1 = new Runnable() {
    public void run() {
        System.out.println("Hello Class A");
    }
};

Using Lambda Expression:

java
Runnable obj1 = () -> {
    System.out.println("Hello Class A");
};
===================================================================================================================
2. Understanding Lambda Syntax
1) () - Represents method parameters. Here, there are no parameters.
2) -> – Lambda operator that separates parameters from the method body.
3) { } – Contains the implementation of the run() method.
===================================================================================================================
3. Why is Runnable a Functional Interface?
=> Runnable contains only one abstract method: run().
=> Functional interfaces can be implemented using Lambda Expressions.
=> Therefore, we can use Lambda Expressions instead of creating a separate class or anonymous inner class.
====================================================================================================================
4. Different ways to implement Runnable
Approach  ===> Syntax
Separate class ===> implements Runnable
Anonymous inner class ===> new Runnable() { }
Lambda expression ===> () -> { }
====================================================================================================================
Important for exams

Remember these points:
1) Lambda Expressions were introduced in Java 8.
2) Runnable is a Functional Interface.
3) Lambda Expressions reduce code length.
4) start() creates a new thread of execution.
5) Calling run() directly does not create a new thread.
6) Both threads execute concurrently, and their output order is not guaranteed.
*/