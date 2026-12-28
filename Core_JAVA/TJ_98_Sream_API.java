
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TJ_98_Sream_API {

    public static void main(String[] args) {

        // Create a List of Integer values
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);

        // Step 1: Convert the List into a Stream
        // Stream<Integer> s1 = nums.stream();

        // Step 2: filter() selects only even numbers
        // Condition: n % 2 == 0
        // Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);

        // Step 3: map() performs an operation on each element
        // Multiply each filtered number by 2
        // Stream<Integer> s3 = s2.map(n -> n * 2);

        // Step 4: reduce() combines all elements into one result
        // 0 is the initial value (identity).
        // c represents the current accumulated value.
        // e represents the current stream element.
        // (c, e) -> c + e adds all elements.
        // int result = s3.reduce(0, (c, e) -> c + e);


        // Stream API using Method Chaining
        // Performs all operations in a single statement.

        int result = nums.stream()          // Convert List into Stream

            .filter(n -> n % 2 == 0)        // Filter even numbers: 4, 2, 6

            .map(n -> n * 2)                // Multiply each number by 2: 8, 4, 12

            .reduce(0, (c, e) -> c + e);    // Add all elements: 0 + 8 + 4 + 12 = 24

        // Print the final result
        System.out.println(result);

        // forEach() can print each element of a stream.
        // s3.forEach(n -> System.out.println(n));
    }
}
/*
Understand Stream API step by step
Original List:- [4, 5, 7, 3, 2, 6]
===================================================================
Step 1: stream() :- Convert List into Stream
[4, 5, 7, 3, 2, 6]
===================================================================
Step 2: filter() :- Select only even numbers
[4, 2, 6]
===================================================================
Step 3: map():- Multiply each number by 2
[8, 4, 12]
===================================================================
Step 4: reduce():- Add all numbers
8 + 4 + 12 = 24
===================================================================
Final Result
24
===================================================================
Important Java Stream Methods
Method	===> Purpose
stream() ===> Creates a stream from a collection.
filter() ===> Filters elements based on a condition.
map() ===> Transforms each element.
reduce() ===> Combines elements into a single result.
forEach() ===> Performs an action on each element.
=================================================================== 
Important interview points:
- filter(), map() are intermediate operations.
- reduce(), forEach() are terminal operations.
- A Stream can be consumed only once.
- Stream API was introduced in Java 8.

*/