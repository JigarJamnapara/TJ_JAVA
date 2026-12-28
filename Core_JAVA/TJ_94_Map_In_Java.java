
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

// Map in Java:
//
// Map is an interface in Java.
// It stores data in Key-Value pairs.
//
// Key   = Unique identifier.
// Value = Data associated with the key.
//
// Examples of Map implementations:
// 1. HashMap
// 2. Hashtable
// 3. LinkedHashMap
// 4. TreeMap


public class TJ_94_Map_In_Java {

    public static void main(String[] args) {

        // Creating a HashMap object.
        // String = Key data type.
        // Integer = Value data type.
        //
        // HashMap does not maintain insertion order.
        // It allows one null key and multiple null values.
        // It is not synchronized (not thread-safe).

        Map<String, Integer> students = new HashMap<>();


        // put() method:
        // Used to insert Key-Value pairs into the Map.
        // Each student name is a key and marks are values.

        students.put("Navin", 56);
        students.put("Susil", 23);
        students.put("Harsh", 28);
        students.put("Vilay", 33);

        // Adding the same key again.
        // Duplicate keys are not allowed in Map.
        // The previous value of Harsh (28) will be replaced by 45.

        students.put("Harsh", 45);


        // Printing the complete HashMap.
        System.out.println(students);


        // get() method:
        // Returns the value associated with the specified key.
        System.out.println(students.get("Harsh"));  // 45
        System.out.println(students.get("Vilay"));  // 33
        System.out.println(students.get("Harsh"));  // 45


        // keySet() method:
        // Returns a Set containing all the keys in the Map.
        System.out.println(students.keySet());


        // Using for-each loop to iterate through the Map.
        // key represents each key in the Map.
        // students.get(key) returns its corresponding value.

        for (String key : students.keySet()) {

            System.out.println(key + " : " + students.get(key));
        }


        // Creating a Hashtable object.
        // Hashtable also stores data in Key-Value pairs.
        //
        // Hashtable is synchronized (thread-safe).
        // It does not allow null keys or null values.
        // It does not maintain insertion order.

        Map<String, Integer> students1 = new Hashtable<>();


        // Adding Key-Value pairs into Hashtable.

        students1.put("Navin", 56);
        students1.put("Susil", 23);
        students1.put("Harsh", 28);
        students1.put("Vilay", 33);

        // Duplicate key:
        // Previous value 28 is replaced with 45.

        students1.put("Harsh", 45);


        // Printing Hashtable values.
        System.out.println("Display HashTable value");

        System.out.println(students1);


        // Getting values using their keys.
        System.out.println(students1.get("Harsh"));  // 45
        System.out.println(students1.get("Vilay"));  // 33
        System.out.println(students1.get("Harsh"));  // 45


        // Displaying all keys of Hashtable.
        System.out.println(students1.keySet());


        // Iterating through Hashtable using for-each loop.
        // IMPORTANT: Use students1.get(key), not students.get(key).
        // Because we are accessing data from students1 Hashtable.

        for (String key : students1.keySet()) {

            System.out.println(key + " : " + students1.get(key));
        }

    }
}
/*
Important Map methods
Method	====> Explanation
put(key, value)	====> Adds or updates a key-value pair.
get(key) ====>	Returns the value associated with a key.
keySet() ====>	Returns all keys as a Set.
values() ====>	Returns all values as a Collection.
remove(key)	====> Removes an entry using its key.
containsKey(key) ====>	Checks whether a key exists.
containsValue(value) ====>	Checks whether a value exists.
size() ====> Returns the number of entries.
=====================================================================
HashMap vs Hashtable
Feature ====> HashMap ====>	Hashtable
Synchronization	====> Not synchronized	====> Synchronized
Thread safety ====>	Not thread-safe	====> Thread-safe
Null key ====> One allowed	====> Not allowed
Null values	====> Allowed ====>	Not allowed
Insertion order	====> Not guaranteed ====> Not guaranteed
Performance	====> Generally faster	====> Generally slower
Introduced	====> Java 1.2	====> Java 1.0

Remember :- Map stores data in Key-Value pairs. Keys must be unique, but values can 
be duplicated. If you insert an existing key again, its previous value gets replaced.
*/