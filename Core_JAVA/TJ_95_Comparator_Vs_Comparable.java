
// Comparator vs Comparable in Java:
//
// Comparable:
// 1. Used for natural/default sorting.
// 2. Available in java.lang package.
// 3. Uses compareTo() method.
// 4. Implemented inside the class.
//
// Comparator:
// 1. Used for custom sorting.
// 2. Available in java.util package.
// 3. Uses compare() method.
// 4. Can be implemented separately from the class.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


// Student class implements Comparable interface.
// We are defining natural sorting based on student age.

class Student implements Comparable<Student> {

    int age;
    String name;

    // Constructor to initialize age and name.
    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // Comparable method:
    // Defines natural sorting based on age.
    // Integer.compare() returns:
    // Negative value if this age is smaller.
    // Zero if both ages are equal.
    // Positive value if this age is greater.

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.age, other.age);
    }

    // toString() method:
    // Returns a readable String representation of Student object.
    // It is automatically called when printing a Student object.

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}


// Main class
public class TJ_95_Comparator_Vs_Comparable {

    public static void main(String[] args) {

        // =========================================
        // PART 1: COMPARATOR WITH INTEGER
        // =========================================

        // Creating an ArrayList to store Integer values.
        List<Integer> nums = new ArrayList<>();

        // Creating Comparator using Anonymous Inner Class.
        // We are sorting numbers based on their last digit.
        //
        // Example:
        // 25 -> Last digit is 5.
        // 16 -> Last digit is 6.
        //
        // compare(i, j):
        // Negative = i comes before j.
        // Zero = Both are equal.
        // Positive = i comes after j.

        Comparator<Integer> com = new Comparator<Integer>() {

            @Override
            public int compare(Integer i, Integer j) {

                // Compare the last digits of two numbers.
                return Integer.compare(i % 10, j % 10);
            }
        };

        // Adding integer values to ArrayList.
        nums.add(25);
        nums.add(16);
        nums.add(42);
        nums.add(33);

        // Displaying original list.
        System.out.println("Original Numbers:");
        System.out.println(nums);

        // Natural sorting using Collections.sort().
        // Integer values are sorted in ascending order.
        Collections.sort(nums);

        System.out.println("\nNatural Sorting:");
        System.out.println(nums);

        // Custom sorting using Comparator.
        // Numbers are sorted according to their last digit.
        Collections.sort(nums, com);

        System.out.println("\nCustom Sorting (Last Digit):");
        System.out.println(nums);


        // =========================================
        // PART 2: COMPARABLE WITH STUDENT
        // =========================================

        // Creating a List to store Student objects.
        List<Student> students = new ArrayList<>();

        // Adding Student objects to ArrayList.
        students.add(new Student(25, "Navin"));
        students.add(new Student(22, "Rahul"));
        students.add(new Student(28, "Harsh"));
        students.add(new Student(20, "Amit"));

        // Displaying original student list.
        System.out.println("\nOriginal Student List:");
        System.out.println(students);

        // Natural sorting using Comparable.
        // Student class implements Comparable<Student>.
        // compareTo() sorts students according to age.
        Collections.sort(students);

        System.out.println("\nStudents Sorted By Age:");
        for (Student s : students) {
            System.out.println(s);
        }


        // =========================================
        // PART 3: COMPARATOR WITH STUDENT
        // =========================================

        // Creating Comparator using Lambda Expression.
        // Custom sorting based on student name.
        //
        // s1 = First student.
        // s2 = Second student.
        // compareToIgnoreCase() compares names alphabetically
        // without considering uppercase/lowercase differences.

        Comparator<Student> nameComparator =
                (s1, s2) -> s1.name.compareToIgnoreCase(s2.name);

        // Sorting Student objects based on name.
        Collections.sort(students, nameComparator);

        System.out.println("\nStudents Sorted By Name:");

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
/*
How does compare() work?
Return value ===> Meaning
Negative ===> First element comes before second.
Zero ===> Both elements are equal for sorting.
Positive ===> First element comes after second.

Important: Your original implementation returns -1 even when both last digits are 
equal. This violates the Comparator contract. Use Integer.compare() instead.
========================================================================
2. Difference between Comparable and Comparator
Feature	===> Comparable	===> Comparator
Package	===> java.lang	===> java.util
Method	===> compareTo() ===> compare()
Sorting	===> Natural sorting ===> Custom sorting
Implementation ===>	Inside the class ===> Separate class, anonymous class or lambda
Sorting criteria ===> Generally one default order ===> Multiple custom orders possible
========================================================================
3. Important sorting methods
// Ascending order
Collections.sort(nums);

// Custom sorting
Collections.sort(nums, com);

// Descending order
Collections.sort(nums, Comparator.reverseOrder());

// Sorting Student by age
Collections.sort(students);

// Sorting Student by name
Collections.sort(students,
    (s1, s2) -> s1.name.compareTo(s2.name));

Remember:- Comparable = Default sorting. Comparator = Custom sorting.

*/