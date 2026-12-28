
// Class B implements the Runnable interface to define Thread B's task
class B implements Runnable {

    // The run() method contains the task performed by Thread B
    public void run() {

        // Loop executes 100 times
        for(int i = 1; i <= 100; i++) {

            // Prints a message from Thread B
            System.out.println("Hello Class B");

            try {
                // Pauses the execution of the current thread for 10 milliseconds
                Thread.sleep(10);

            } catch (InterruptedException e) {

                // Handles the exception if the thread is interrupted
                e.printStackTrace();
            }
        }
    }
}


// Main class of the Java program
public class TJ_881_Runable_VS_Threads {

    // Main method: execution of the program starts here
    public static void main(String[] args) {

        // Creating an object of Runnable using an Anonymous Inner Class
        // Anonymous class means a class without a name
        // We are directly implementing the Runnable interface without creating a separate class
        Runnable obj1 = new Runnable() {

            // Implementing the run() method of the Runnable interface
            public void run() {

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
            }
        };

        // Creating an object of class B
        // Runnable reference stores the object of class B
        Runnable obj2 = new B();

        // Creating Thread t1 and passing obj1 to its constructor
        // Thread class will execute the run() method of the anonymous class
        Thread t1 = new Thread(obj1);

        // Creating Thread t2 and passing obj2 to its constructor
        // Thread class will execute the run() method of class B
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
1. Anonymous Inner Class :- An anonymous inner class is a class that does not have a name.

In this example:

Runnable obj1 = new Runnable() {
    public void run() {
        System.out.println("Hello Class A");
    }
};

=> new Runnable() creates an implementation of the Runnable interface.
=> { } contains the implementation of its run() method.
=> We do not need to create a separate class using implements Runnable.
=> obj1 stores the reference to the anonymous class object.
================================================================================================================
2. Two ways of implementing Runnable
Separate class  ===> Anonymous inner class
class B implements Runnable  ===> new Runnable() { }
Requires a separate class. ===> No separate named class required.
Useful for reusable tasks. ===> Useful for one-time tasks.
================================================================================================================
3. Important execution flow
main() method
 ||
Thread t1 (Anonymous Runnable)  Hello Class A

Thread t2 (Class B) Hello Class B

Both threads execute concurrently.

Note: This example demonstrates two approaches to implementing the Runnable interface: a separate class (B) and an anonymous 
inner class (obj1). Both are passed to Thread objects and started using start().


*/