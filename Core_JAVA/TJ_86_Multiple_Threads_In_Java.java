// Class A extends the Thread class to create a thread
class A extends Thread {

    // The run() method contains the task performed by this thread
    public void run() {

        // Loop runs 20 times
        for(int i = 1; i <= 20; i++) {

            // Prints the message from Thread A
            System.out.println("Hello Class A");
        }
    }
}


// Class B also extends the Thread class
class B extends Thread {

    // The run() method defines the task for Thread B
    public void run() {

        // Loop runs 20 times
        for(int i = 1; i <= 20; i++) {

            // Prints the message from Thread B
            System.out.println("Hello Class B");
        }
    }
}


// Main class of the Java program
public class TJ_86_Multiple_Threads_In_Java {

    // Main method: execution of the program starts here
    public static void main(String[] args) {

        // Creating an object of class A (Thread A)
        A obj1 = new A();

        // Creating an object of class B (Thread B)
        B obj2 = new B();

        // start() starts Thread A and internally calls its run() method
        obj1.start();

        // start() starts Thread B and internally calls its run() method
        obj2.start();

        // Both threads execute independently and concurrently
        // Their output order is not fixed because the thread scheduler
        // decides which thread gets CPU time.
    }
}
/*
Important points to remember
1. Thread: A thread is a lightweight unit of execution.
2. extends Thread: Used to create a thread by inheriting the Thread class.
3. run(): Contains the code that a thread will execute.
4. start(): Starts a new thread and internally invokes the run() method.
5. Multiple Threads: Here, two threads (A and B) execute concurrently.
6. Output: Each thread prints its message 20 times, but the order of printing is not fixed.

Note: Always use start() instead of directly calling run() when you want to achieve multithreading.


*/