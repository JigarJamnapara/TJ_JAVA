
// Class A implements the Runnable interface to define Thread A's task
class A implements Runnable {

    // The run() method contains the task performed by Thread A
    // It must be implemented because Runnable is an interface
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
}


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
public class TJ_88_Runable_VS_Threads {

    // Main method: execution of the program starts here
    // Note: Correct spelling is main(), not mian()
    public static void main(String[] args) {

        // Creating an object of class A
        // Runnable reference stores the object of class A
        Runnable obj1 = new A();

        // Creating an object of class B
        // Runnable reference stores the object of class B
        Runnable obj2 = new B();

        // Creating Thread t1 and passing obj1 to its constructor
        // Thread class will execute the run() method of class A
        Thread t1 = new Thread(obj1);

        // Creating Thread t2 and passing obj2 to its constructor
        // Thread class will execute the run() method of class B
        Thread t2 = new Thread(obj2);

        // start() starts Thread t1 and internally invokes obj1's run() method
        t1.start();

        // start() starts Thread t2 and internally invokes obj2's run() method
        t2.start();

        // Both threads execute concurrently
        // The order of output is not fixed because of thread scheduling
    }
}
/*
Important concepts to remember
1. Runnable Interface
=> Runnable is an interface in Java.
=> It contains an abstract run() method.
=> A class implements Runnable to define the task that a thread will perform.
=> It allows a class to extend another class because Java supports implementing multiple interfaces.
=================================================================================================================
2. Creating a Thread using Runnable

Runnable obj1 = new A();
Thread t1 = new Thread(obj1);
t1.start();

Explanation:
=>Runnable obj1 = new A(); creates an object of class A.
=> new Thread(obj1); creates a thread and assigns the Runnable task to it.
=> t1.start(); starts the new thread and executes the run() method.
=================================================================================================================
3. Difference between Thread and Runnable
Thread ===> Runnable
Thread is a class.  ===> Runnable is an interface.
We extend the Thread class. ===> We implement the Runnable interface.
Cannot extend another class simultaneously. ===> Can extend another class.
Task and thread are combined in one class. ===> Task and thread are separated.
Less flexible for class inheritance. ===> More flexible and commonly preferred.

Important for exams
Remember: Implementing the Runnable interface does not itself create a new thread. We must pass its object to the Thread class and 
call start() to execute it in a separate thread.

*/