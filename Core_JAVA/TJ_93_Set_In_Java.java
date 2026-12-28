
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TJ_93_Set_In_Java {

    public static void main(String[] args) {

        // ==========================================
        // 1. HASHSET
        // ==========================================

        // Set is an interface.
        // HashSet is a class that implements Set.
        // HashSet does not allow duplicate elements.
        // HashSet does not maintain insertion order.
        Set<Integer> nums = new HashSet<Integer>();

        // Adding elements into HashSet
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);

        // Duplicate element will be ignored
        nums.add(6);

        System.out.println("HashSet Elements:");

        // Enhanced for loop to iterate HashSet
        for (int n : nums) {
            System.out.println(n);
        }


        // ==========================================
        // 2. TREESET
        // ==========================================

        // TreeSet is a class that implements NavigableSet.
        // TreeSet does not allow duplicate elements.
        // TreeSet automatically stores elements in sorted order.
        // Default sorting order is ascending order.
        Set<Integer> nums2 = new TreeSet<Integer>();

        // Adding elements into TreeSet
        nums2.add(62);
        nums2.add(54);
        nums2.add(82);
        nums2.add(21);

        // Duplicate element will be ignored
        nums2.add(62);

        System.out.println("TreeSet Elements:");

        // Enhanced for loop to iterate TreeSet
        // Elements will be printed in ascending order
        for (int n : nums2) {
            System.out.println(n);
        }


        // ==========================================
        // 3. COLLECTION WITH TREESET
        // ==========================================

        // Collection is the parent interface of Set.
        // We can store a TreeSet object in a Collection reference.
        // This is called Upcasting.
        Collection<Integer> nums3 = new TreeSet<Integer>();

        // Adding elements
        nums3.add(62);
        nums3.add(54);
        nums3.add(82);
        nums3.add(21);

        System.out.println("Using Iterator:");

        // iterator() returns an Iterator object.
        // Iterator is used to traverse collection elements.
        Iterator<Integer> values = nums3.iterator();

        // hasNext() checks whether another element is available.
        // next() returns the next element.
        while (values.hasNext()) {

            System.out.println(values.next());
        }

    }
}
/*
HashSet vs TreeSet
HashSet                <===> TreeSet
No duplicates.         <===>  No duplicates.
No guaranteed order.    <===>  Sorted order.
Generally faster lookup.  <===>   Uses a tree-based structure.   
===================================================================================================
2. Set hierarchy in Java

Iterable (Interface)
        ||||
Collection (Interface)
        ||||
Set (Interface)
        ||||
HashSet <==============> SortedSet / NavigableSet
                                 ||||   
                                TreeSet
===================================================================================================
3. Important differences

Feature =======> HashSet =======> TreeSet
Duplicates =======> Not allowed =======> Not allowed
Insertion order =======> Not maintained =======> Not maintained
Sorting =======> No =======>  Ascending by default
Null values =======> One null allowed =======> Generally no null
Internal structure =======> Hash table =======> Tree (Red-Black Tree)
Performance =======> Average O(1) basic operations =======> O(log n) basic operations

===================================================================================================
4. Important Iterator methods

Method  =====> Description
iterator()  =====> Creates an iterator
hasNext() =====> Checks whether next element exists
next() =====> Returns next element
remove() =====> Removes the last returned element
===================================================================================================
5. Real-world examples
1. HashSet: Store unique email IDs.
2. TreeSet: Store unique employee IDs in sorted order.
3. Iterator: Read collection elements one by one.
===================================================================================================
Remember for interviews:
1. Set does not allow duplicate elements.
2. HashSet does not guarantee insertion order.
3. TreeSet stores elements in sorted order.
4. Iterator is used to traverse collection elements.
5. hasNext() checks the next element.
6. next() retrieves the next element.
7. Collection is the parent interface of Set.
*/