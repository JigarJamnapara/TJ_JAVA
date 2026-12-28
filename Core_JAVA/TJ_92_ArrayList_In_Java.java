
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TJ_92_ArrayList_In_Java {

    public static void main(String[] args) {

        // ==========================================
        // 1. COLLECTION WITH GENERICS
        // ==========================================

        // Collection is an interface.
        // ArrayList is a class that implements Collection.
        // <Integer> means this collection stores Integer values.
        Collection<Integer> nums = new ArrayList<Integer>();

        // Adding elements into ArrayList
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);

        // Enhanced for loop to iterate Collection
        for (int n : nums) {
            System.out.println("Display Output of Collection " + n);
        }

        // ==========================================
        // 2. RAW COLLECTION (WITHOUT GENERICS)
        // ==========================================

        // Raw Collection means no data type is specified.
        // It can store different types of objects.
        // Not recommended because type casting is required.
        Collection nums2 = new ArrayList();

        nums2.add(10);
        nums2.add(20);
        nums2.add(30);

        // Object is the parent class of all Java classes.
        for (Object n : nums2) {

            // Type casting Object into Integer
            int num2 = (Integer) n;

            // Multiplying each number by 2
            System.out.println("Display Output of RAW Collection " + num2 * 2);
        }

        // ==========================================
        // 3. LIST WITH ARRAYLIST
        // ==========================================

        // List is an interface.
        // ArrayList is its implementation class.
        // List supports duplicate elements.
        // List maintains insertion order.
        // List provides index-based access.
        List<Integer> li = new ArrayList<Integer>();

        // Adding elements
        li.add(6);
        li.add(5);
        li.add(8);
        li.add(2);

        // indexOf() returns the index of the given element.
        // Here, element 2 is at index 3.
        System.out.println("Display Output of List Array " + li.indexOf(2));

        // get() returns the element at the specified index.
        // Index 2 contains value 8.
        System.out.println("Display Output of List Array " + li.get(2));
    }
}
/*
Important concepts explained
1. Collection vs List

Collection  <======================>  List
Parent interface of List  <======================> Child interface of Collection
Does not provide index-based access <======================> Provides index-based access
Does not guarantee insertion order <======================> Maintains insertion order
No get() method <======================>  Has get() method
==================================================================================================================
2. Generics vs Raw Collection
With Generics:
java

Collection<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);

// No manual type casting required
for (int n : nums) {
    System.out.println(n);
}
-------------------------------------------------------------------------------------------------------------
Without Generics (Raw Collection):
java

Collection nums = new ArrayList();

nums.add(10);
nums.add(20);

// Manual type casting required
for (Object n : nums) {
    int num = (Integer) n;
    System.out.println(num);
}
==================================================================================================================
3. Important ArrayList methods

Method  <=====> Purpose <=====> Example
add() <=====> Add element <=====> li.add(10)
get() <=====> Get element by index <=====> li.get(2)
indexOf() <=====> Find element index <=====> li.indexOf(10)
remove() <=====> Remove element <=====> li.remove(0)
size() <=====> Get number of elements <=====> li.size()
contains() <=====> Check element exists <=====> li.contains(10)
clear() <=====> Remove all elements <=====> li.clear()
==================================================================================================================
Remember:
1. Collection is an interface.
2. List extends Collection.
3. ArrayList implements List.
4. Generics provide type safety.
5. ArrayList index starts from 0.
6. Prefer ArrayList<Integer> over raw ArrayList when storing integers.

*/