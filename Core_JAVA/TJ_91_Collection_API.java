// Import Collection classes
import java.util.*;

public class TJ_91_Collection_API {

    public static void main(String[] args) {

        // ==========================================
        // 1. LIST
        // ==========================================
        // List allows duplicate elements.
        // List maintains insertion order.
        // We can access elements using index.

        List<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Apple"); // Duplicate allowed

        System.out.println("List: " + list);

        // Access element using index
        System.out.println(list.get(0));

        // Remove element
        list.remove("Banana");

        System.out.println("After removing: " + list);


        // ==========================================
        // 2. SET
        // ==========================================
        // Set does not allow duplicate elements.
        // HashSet does not guarantee insertion order.

        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10); // Duplicate not allowed

        System.out.println("Set: " + set);


        // ==========================================
        // 3. QUEUE
        // ==========================================
        // Queue generally follows FIFO.
        // FIFO = First In First Out.
        // LinkedList can be used to implement Queue.

        Queue<String> queue = new LinkedList<>();

        queue.add("A");
        queue.add("B");
        queue.add("C");

        System.out.println("Queue: " + queue);

        // peek() returns the first element without removing it
        System.out.println("First element: " + queue.peek());

        // poll() returns and removes the first element
        System.out.println("Removed: " + queue.poll());

        System.out.println("After poll: " + queue);


        // ==========================================
        // 4. MAP
        // ==========================================
        // Map stores data in Key-Value pairs.
        // Keys must be unique.
        // Values can be duplicated.
        // HashMap does not guarantee insertion order.

        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "JavaScript");

        System.out.println("Map: " + map);

        // Access value using key
        System.out.println("Key 1: " + map.get(1));

        // Update existing value
        map.put(1, "Spring Boot");

        System.out.println("Updated Map: " + map);

        // Remove entry using key
        map.remove(2);

        System.out.println("After removing: " + map);


        // ==========================================
        // 5. ITERATING COLLECTIONS
        // ==========================================

        // Iterating List using for-each loop
        System.out.println("List elements:");

        for (String item : list) {
            System.out.println(item);
        }


        // Iterating Map using entrySet()
        System.out.println("Map elements:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {

            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
        }
    }
}
/*
Java Collection Framework provides ready-made classes and interfaces to store and manipulate groups of objects.

Interface  ===> Implementation classes ===> Description
List ===> ArrayList, LinkedList, Vector ===> Allows duplicates
Set ===> HashSet, LinkedHashSet, TreeSet ===> No duplicates
Queue ===> PriorityQueue, LinkedList ===> Processes elements in queue order
Map ===> HashMap, LinkedHashMap, TreeMap ===> Key-value pairs
==============================================================================================================
2. Important differences

Feature ===> List ===> Set ===> Queue ===> Map
Duplicates ===> Yes ===> No ===> Yes ===> Keys: No
Insertion order ===> Yes ===> Depends on implementation ===> Depends on implementation ===> Depends on implementation
Index-based access ===> Yes ===> No ===> No ===> No
Key-value pair ===> No ===> No ===> No ===> Yes
==============================================================================================================
3. Real-world examples
1. List: Student names in a classroom. Multiple students can have the same name.
2. Set: Unique employee IDs. Duplicate IDs are not allowed.
3. Queue: Ticket booking requests. Requests can be processed in FIFO order.
4. Map: Employee ID and employee name. ID acts as the key, and name acts as the value.
==============================================================================================================
4. Important interview points
=> Collection is an interface, not a class.
=> Collections is a utility class that provides methods like sort(), reverse(), and max().
=> Map is part of the Collection Framework but does not extend the Collection interface.
=> ArrayList uses a dynamic array internally.
=> LinkedList uses linked nodes internally.
=> HashSet internally uses a HashMap.
=> HashMap stores data in key-value pairs.
=> TreeSet stores unique elements in sorted order.
=> HashMap allows one null key and multiple null values.
==============================================================================================================
Remember:
1. List = Ordered + Duplicates allowed.
2. Set = Unique elements.
3. Queue = Processing elements.
4. Map = Key-value pairs.
*/