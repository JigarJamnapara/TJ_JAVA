
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class TJ_99_Map_Filter_Reduce_Sorted {

    public static void main(String[] args) {

        // Create a List of Integer values
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);


        // ------------------------------------------------
        // 1. FUNCTION INTERFACE
        // ------------------------------------------------

        // Function is a Functional Interface.
        // It accepts one input and returns one output.
        // apply() is its abstract method.
        //
        // Here:
        // Input  = Integer
        // Output = Integer
        //
        // Example: 5 -> 5 * 2 -> 10

        Function<Integer, Integer> fun = new Function<Integer, Integer>() {

            @Override
            public Integer apply(Integer n) {

                // Multiply the given number by 2
                return n * 2;
            }
        };

        // Calling apply() method
        System.out.println("Function Result: " + fun.apply(5));
        // Output: Function Result: 10


        // ------------------------------------------------
        // 2. PREDICATE INTERFACE
        // ------------------------------------------------

        // Predicate is a Functional Interface.
        // It accepts one input and returns a boolean value.
        // test() is its abstract method.
        //
        // Example:
        // 4 % 2 == 0 -> true
        // 5 % 2 == 0 -> false

        Predicate<Integer> p = new Predicate<Integer>() {

            @Override
            public boolean test(Integer n) {

                // Check whether the number is even
                if (n % 2 == 0)
                    return true;
                else
                    return false;
            }
        };

        // Calling test() method
        System.out.println("Predicate Result: " + p.test(4));
        // Output: true


        // ------------------------------------------------
        // 3. STREAM API: FILTER + MAP + REDUCE
        // ------------------------------------------------

        // Performs all operations using Method Chaining.

        int result = nums.stream()          // Convert List into Stream

            .filter(p)                      // Filter even numbers
                                            // Result: 4, 2, 6

            .map(fun)                       // Multiply each number by 2
                                            // Result: 8, 4, 12

            .reduce(0, (c, e) -> c + e);    // Add all elements
                                            // 0 + 8 + 4 + 12 = 24


        // Print the final result
        System.out.println("Final Result: " + result);
        // Output: 24

    }
}
/*
2. Understand each concept with examples
A. Function Interface :- A Function takes one input and returns one output.

Syntax:
Function<InputType, ReturnType>

Example:
Function<Integer, Integer> fun = n -> n * 2;

System.out.println(fun.apply(5)); //10
==================================================================================
B. Predicate Interface :- A Predicate takes one input and returns either true or false.

Example:
Predicate<Integer> p = n -> n % 2 == 0;

System.out.println(p.test(4)); // true
System.out.println(p.test(5)); // false
==================================================================================
C. filter() Method :- Filters elements based on a condition.
nums.stream()
    .filter(n -> n % 2 == 0)
    .forEach(n -> System.out.println(n));
Output:
4
2
6
==================================================================================
D. map() Method :- Transforms each element into another value.
nums.stream()
    .map(n -> n * 2)
    .forEach(n -> System.out.println(n));

Output:
8
10
14
6
4
12
==================================================================================
E. reduce() Method :- Combines all elements into a single result.
int result = nums.stream()
    .reduce(0, (c, e) -> c + e);
System.out.println(result);

Output:
27
==================================================================================
F. sorted() Method :- Sorts elements in ascending order by default.
nums.stream()
    .sorted()
    .forEach(n -> System.out.println(n));

Output:
2
3
4
5
6
7
==================================================================================
For descending order:
nums.stream()
    .sorted((a, b) -> b - a)
    .forEach(n -> System.out.println(n));
Output:
7
6
5
4
3
2
==================================================================================
3. Stream API execution flow
Original List [4, 5, 7, 3, 2, 6]
|||||
filter() Even numbers: [4, 2, 6]
|||||
map() Multiply by 2: [8, 4, 12]
|||||
reduce() 8 + 4 + 12 = 24
Final Result: 24
==================================================================================
4. Important interview differences
Interface ===> Abstract method	===> Returns
Consumer ===> accept() ===> void
Predicate ===>	test() ===>	boolean
Function ===> apply() ===> Any type
Supplier ===> get()	===> Any type
==================================================================================
Remember:
- Predicate → Checks a condition.
- Function → Performs transformation.
- Consumer → Consumes a value without returning anything.
- Supplier → Supplies a value without taking input.
==================================================================================
5. Java practice question
Try this yourself:

Given the list:
List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30, 35);


Use Stream API to:
1. Filter numbers greater than 20.
2. Multiply each number by 2.
3. Sort numbers in ascending order.
4. Calculate the sum using reduce().
Expected output:
170

Hint: Use filter(), map(), sorted(), and reduce() in sequence.
*/