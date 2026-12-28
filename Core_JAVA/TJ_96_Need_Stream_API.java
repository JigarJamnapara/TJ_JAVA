
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


// Main class
public class TJ_96_Need_Stream_API {

    public static void main(String[] args) {

        // =========================================
        // PART 1: Creating an ArrayList
        // =========================================

        // Creating an ArrayList to store Integer values.
        List<Integer> nums = new ArrayList<>();

        // Adding an element to the ArrayList.
        nums.add(4);

        // Printing the complete ArrayList.
        System.out.println("ArrayList:");
        System.out.println(nums);


        // =========================================
        // PART 2: Creating a List using Arrays.asList()
        // =========================================

        // Arrays.asList() converts multiple values into a List.
        // This list has a fixed size, so we cannot add or remove elements.
        // However, we can update existing elements using set().

        List<Integer> num = Arrays.asList(4, 5, 6, 7, 3, 9);


        // =========================================
        // PART 3: Iterating using a Traditional for loop
        // =========================================

        // Traditional for loop:
        // i starts from 0.
        // i < num.size() checks the list size.
        // num.get(i) retrieves the element at the specified index.

        System.out.println("\nUsing Traditional For Loop:");

        for (int i = 0; i < num.size(); i++) {

            System.out.println(num.get(i));
        }


        // =========================================
        // PART 4: Iterating using Enhanced for loop
        // =========================================

        // Enhanced for loop (for-each):
        // Directly retrieves each element from the List.
        // No need to use an index or get() method.

        System.out.println("\nUsing Enhanced For Loop:");

        for (int n : num) {

            System.out.println(n);
        }


        // =========================================
        // PART 5: Iterating using forEach()
        // =========================================

        // forEach() is a method available in the Iterable interface.
        // It accepts a Consumer functional interface.
        // Lambda expression provides the implementation.
        //
        // n represents each element of the List.
        // System.out.println(n) prints each element.

        System.out.println("\nUsing forEach() Method:");

        num.forEach(n -> System.out.println(n));


        // =========================================
        // PART 6: Normal Loop - Filter and Transform
        // =========================================

        // Requirement:
        // 1. Find even numbers from the List.
        // 2. Multiply each even number by 2.
        // 3. Calculate the sum of the resulting numbers.

        int sum = 0;

        for (int n : num) {

            // Checking whether the number is even.
            // If n % 2 == 0, the number is even.

            if (n % 2 == 0) {

                // Multiply the even number by 2.
                n = n * 2;

                // Add the transformed number to sum.
                sum = sum + n;
            }
        }

        // Printing the final sum.
        System.out.println("\nSum using Normal Loop:");
        System.out.println(sum);


        // =========================================
        // PART 7: Using Stream API
        // =========================================

        // Stream API:
        // Introduced in Java 8.
        // It provides a clean and readable way to process collections.
        //
        // filter()  = Selects even numbers.
        // map()     = Multiplies each selected number by 2.
        // reduce()  = Adds all transformed numbers.
        // sum()     = Alternative for adding numeric stream elements.

        int streamSum = num.stream()

                // Filter only even numbers.
                .filter(n -> n % 2 == 0)

                // Multiply each even number by 2.
                .map(n -> n * 2)

                // Calculate the sum of all transformed numbers.
                .mapToInt(n -> n)
                .sum();

        // Printing the result using Stream API.
        System.out.println("\nSum using Stream API:");
        System.out.println(streamSum);
    }
}

/*
2. Understanding Stream API methods
Method	===> Purpose ===> Example
stream() ===> Creates a stream from a collection ===> num.stream()
filter() ===> Filters elements based on a condition	===> filter(n -> n % 2 == 0)
map() ===> Transforms each element	===> map(n -> n * 2)
sorted() ===> Sorts elements ===> sorted()
distinct() ===> Removes duplicate elements ===>	distinct()
forEach() ===> Performs an action on each element ===> forEach(System.out::println)
reduce() ===> Combines elements into one result	===> reduce(0, Integer::sum)
count()	===> Counts stream elements	===> count()
==========================================================================
3. Stream API execution flow
Original List(4, 5, 6, 7, 3, 9)
||
filter() => Select even numbers => 4, 6
|| 
map() => Multiply by 2 => 8, 12
||
sum() => 20
==========================================================================

4. Important Stream API concepts
There are two main types of operations:
Intermediate Operations	===> Terminal Operations
filter() ===> forEach()
map() ===> collect()
sorted() ===> count()
distinct() ===>	reduce()
limit()	===> sum() (on numeric streams)
- Intermediate operations: Return another stream and are generally lazy.
- Terminal operations: Produce a result or perform an action and trigger stream 
processing.
=======================================================================================
Important note: Stream API does not modify the original List when you use operations 
like filter() and map(). Also, a Stream cannot be reused after a terminal operation.

Remember
 Java Stream API was introduced in Java 8. It makes collection processing easier using 
 operations such as filter(), map(), sorted(), and reduce().

*/