
// Class A extends the Thread class to create Thread A
class A extends Thread {

    // The run() method contains the task performed by Thread A
    public void run() {

        // Loop executes 100 times
        for(int i = 1; i <= 100; i++) {

            // Prints a message from Thread A
            System.out.println("Hello Class A");

            try {
                // Pauses the execution of Thread A for 10 milliseconds
                // During this time, another thread may get CPU time
                Thread.sleep(10);

            } catch (InterruptedException e) {

                // Handles the exception if the thread is interrupted
                e.printStackTrace();
            }
        }
    }
}


// Class B extends the Thread class to create Thread B
class B extends Thread {

    // The run() method contains the task performed by Thread B
    public void run() {

        // Loop executes 100 times
        for(int i = 1; i <= 100; i++) {

            // Prints a message from Thread B
            System.out.println("Hello Class B");

            try {
                // Pauses the execution of Thread B for 10 milliseconds
                Thread.sleep(10);

            } catch (InterruptedException e) {

                // Handles the exception if the thread is interrupted
                e.printStackTrace();
            }
        }
    }
}


// Main class of the Java program
public class TJ_87_Threads_Priority_In_Java {

    // Main method: execution of the program starts here
    public static void main(String[] args) {

        // Creating an object of class A (Thread A)
        A obj1 = new A();

        // Creating an object of class B (Thread B)
        B obj2 = new B();

        // getPriority() returns the priority of Thread A
        // Default thread priority is 5 (NORM_PRIORITY)
        System.out.println(obj1.getPriority());

        // start() starts Thread A and internally invokes its run() method
        obj1.start();

        try {
            // Main thread pauses execution for 5 milliseconds
            // This gives Thread A an opportunity to start execution
            Thread.sleep(5);

        } catch (InterruptedException e) {

            // Handles the exception if the main thread is interrupted
            e.printStackTrace();
        }

        // start() starts Thread B and internally invokes its run() method
        obj2.start();

        // Both threads execute concurrently
        // Thread scheduling is controlled by the JVM and operating system
        // The output order is not fixed and may change on each execution
    }
}

/*
Important concepts to remember
Method ===>  Explanation
getPriority() ===> Returns the priority of a thread.
setPriority() ===> Sets the priority of a thread.
sleep(10) ===> Pauses the current thread for approximately 10 milliseconds.
start() ===> Starts a new thread.
run() ===> Contains the task executed by the thread.
====================================================================================================
Thread Priority in Java
Java provides three standard priority constants:

Priority  ===> Constant ===> Value

Minimum ===> MIN_PRIORITY ===> 1
Normal ===> NORM_PRIORITY ===> 5
Maximum ===> MAX_PRIORITY ===> 10

Important points:
1. Default priority of a thread is normally inherited from its parent thread. The main thread has priority 5 by default.
2. Higher-priority threads may get preference from the thread scheduler.
3. Thread priority does not guarantee execution order.
4. Thread.sleep() pauses the currently executing thread, not all threads.
5. InterruptedException occurs when a sleeping or waiting thread is interrupted.

Note: In your program, obj1.getPriority() prints 5 because Thread A inherits the default priority of the main thread.


*/