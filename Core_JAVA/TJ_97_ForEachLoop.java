
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class TJ_97_ForEachLoop {

    public static void main(String[] args) {

        // Create a List of Integer values using Arrays.asList()
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);

        // Approach 1: Using an Anonymous Inner Class
        // Consumer is a Functional Interface.
        // It has one abstract method called accept().
        Consumer<Integer> con1 = new Consumer<Integer>() {

            // accept() receives an Integer value as an argument
            // and prints that value on the console.
            @Override
            public void accept(Integer n) {
                System.out.println(n);
            }
        };

        // Approach 2: Using a Lambda Expression
        // Lambda expression provides a shorter way
        // to implement the Consumer interface.
        Consumer<Integer> con2 = n -> System.out.println(n);

        // forEach() iterates through every element in the list.
        // It passes each element to the Consumer's accept() method.
        nums.forEach(con2);

        // We can also use the anonymous inner class:
        // nums.forEach(con1);
    }
}
/*
Important concepts
Concept	===> Explanation
Consumer<T>	===> Functional interface that accepts one argument and returns nothing.
accept() ===> Abstract method of Consumer.
Anonymous Inner Class ===> Traditional way to implement an interface.
Lambda Expression ===> Shorter way to implement a functional interface.
forEach() ===> Iterates through each element of a collection.

*/