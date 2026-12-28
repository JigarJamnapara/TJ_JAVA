// Counter class maintains a shared count variable
class Counter {

    int count; // Shared variable accessed by multiple threads

    // synchronized ensures that only one thread can execute
    // this method at a time on the same Counter object
    public synchronized void increment() {

        count++; // Increment the count by 1
    }
}


// Main class
public class TJ_89_Race_Condition {

    public static void main(String[] args) throws InterruptedException {

        // Creating a single Counter object shared by both threads
        Counter c = new Counter();

        // First thread's task
        Runnable obj1 = () -> {

            // Increment count 1000 times
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        // Second thread's task
        Runnable obj2 = () -> {

            // Increment count 1000 times
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        // Creating two threads using Runnable objects
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        // Starting both threads
        // Both threads execute concurrently
        t1.start();
        t2.start();

        // join() makes the main thread wait until t1 completes
        t1.join();

        // Main thread waits until t2 completes
        t2.join();

        // Printing the final value after both threads finish
        System.out.println(c.count);
    }
}
/*
Important concepts
1. Race Condition: When multiple threads access and modify shared data simultaneously, unexpected 
                   results can occur.
2. synchronized: Ensures that only one thread at a time can execute the increment() method on the 
                 same Counter object.
3. join(): Makes the main thread wait until the specified thread finishes execution.
4. Shared Object: Both threads use the same Counter object (c), so they modify the same count
                   variable.
=============================================================================================================
Expected output :- 2000

Why 2000?
1. Thread 1 increments the count 1000 times.
2. Thread 2 increments the count 1000 times.
3. Total = 1000 + 1000 = 2000.

Remember: Without synchronized, a race condition can occur, and the final output may be less than 2000. With synchronized, the increment 
operation is thread-safe in this example.
*/