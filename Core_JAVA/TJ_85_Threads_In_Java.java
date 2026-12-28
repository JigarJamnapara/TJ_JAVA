
public class TJ_85_Threads_In_Java {

    public static void main(String[] args) {

        // ==========================================
        // 1. MAIN THREAD
        // ==========================================

        // Every Java program starts execution
        // from the main() method.
        //
        // The main thread is automatically created by JVM.

        System.out.println("Main thread started");


        // ==========================================
        // 2. CREATING THREAD USING THREAD CLASS
        // ==========================================

        // Creating an object of MyThread class.
        // MyThread extends the Thread class.

        MyThread t1 = new MyThread();

        // start() creates a new thread and internally
        // calls the run() method.
        //
        // Example: t1 starts executing independently.

        t1.start();


        // ==========================================
        // 3. CREATING THREAD USING RUNNABLE INTERFACE
        // ==========================================

        // Creating an object of MyRunnable class.
        // MyRunnable implements the Runnable interface.

        MyRunnable obj = new MyRunnable();

        // Passing Runnable object to Thread constructor.
        Thread t2 = new Thread(obj);

        // start() starts the second thread.
        t2.start();


        // ==========================================
        // 4. MAIN THREAD EXECUTION
        // ==========================================

        // Main thread continues its own execution.
        // All three threads can execute concurrently.

        for (int i = 1; i <= 5; i++) {

            System.out.println("Main Thread: " + i);
        }

        System.out.println("Main thread completed");
    }
}


// ==========================================
// 5. THREAD CLASS IMPLEMENTATION
// ==========================================

// Extending Thread class is one way
// to create a thread in Java.

class MyThread extends Thread {

    // run() contains the task that the thread executes.
    // It is executed when start() is called.

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Thread Class: " + i);
        }
    }
}


// ==========================================
// 6. RUNNABLE INTERFACE IMPLEMENTATION
// ==========================================

// Implementing Runnable is another way
// to create a thread in Java.

class MyRunnable implements Runnable {

    // Implementing the run() method
    // because Runnable is a functional interface.

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Runnable Interface: " + i);
        }
    }
}
/*
======================================================================================================
1. What is a Thread in Java?
A thread is a lightweight unit of execution within a program.
For example, imagine a music application:
=> Thread 1: Plays music.
=> Thread 2: Downloads songs.
=> Thread 3: Displays song information.

All these tasks can execute concurrently.
======================================================================================================
2. Two ways to create a thread
Method 1: Extending Thread class

java
class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }
}

// Creating and starting thread
MyThread t1 = new MyThread();
t1.start();
======================================================================================================
Method 2: Implementing Runnable interface

java
class MyRunnable implements Runnable {

    public void run() {
        System.out.println("Runnable is running");
    }
}

// Creating and starting thread
MyRunnable obj = new MyRunnable();
Thread t1 = new Thread(obj);
t1.start();
======================================================================================================
3. Difference between start() and run()
This is a very important Java interview question.

start()  ===>    run()
Starts a new thread.   ===> Executes like a normal method if called directly.
JVM schedules the new thread.  ===> No new thread is created by a direct call.
Executes the run() method on the new thread.  ===> Executes on the current thread.

Example:
MyThread t1 = new MyThread();

t1.start(); // Creates a new thread.
t1.run();   // Normal method call.
======================================================================================================
4. Important Thread methods
Method ===> Purpose
start() ===> Starts a new thread.
run() ===> Contains thread execution logic.
sleep() ===> Pauses the current thread temporarily.
join() ===> Waits for another thread to finish.
isAlive() ===> Checks whether a thread is still alive.
getName() ===> Returns thread name.
setName() ===> Changes thread name.
currentThread() ===> Returns currently executing thread.
======================================================================================================
5. Example of sleep() method

public class Test {

    public static void main(String[] args) throws InterruptedException {

        for (int i = 1; i <= 5; i++) {

            System.out.println(i);

            // Pauses the current thread for 1 second.
            Thread.sleep(1000);
        }
    }
}

Output (one number per second):
1
2
3
4
5
My recommendation: Learn these topics in order: Thread creation → start() vs run() → sleep() → join() → Thread life cycle → Synchronization. 
This will give you a strong foundation in Java multithreading.
*/