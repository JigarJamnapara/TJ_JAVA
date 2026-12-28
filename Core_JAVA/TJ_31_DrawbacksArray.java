/*
Drawbacks of Array in Java
An array is used to store multiple values of the same data type, but it has some limitations.

1. Fixed Size
Once an array is created, its size cannot be changed.
We cannot increase or decrease its size dynamically.
Example:
int arr[] = new int[5];
// We cannot change the size of arr to 10.

======================================================================================================================
2. Stores Same Type of Data
An array can store elements of the same data type.
We cannot directly store different data types in a primitive array.

Example:
int arr[] = {10, 20, 30};

// Cannot store String values directly.

======================================================================================================================
3. Memory Wastage
- If we declare an array of 100 elements but use only 10, the remaining memory is unused.
======================================================================================================================
4. Difficult Insertion and Deletion
Inserting or deleting elements in the middle of an array requires shifting other elements.

This makes insertion and deletion time-consuming.
======================================================================================================================
5. No Built-in Dynamic Operations
Arrays do not provide built-in methods like add(), remove(), and contains().

We need to write our own logic for these operations.
======================================================================================================================
6. Searching Can Be Time-Consuming
- If an array is not sorted, we may need to check every element to find a particular value.
======================================================================================================================
7. Difficult to Increase Capacity
- If we need more space, we must create a new larger array and copy the existing elements.

Quick Revision
Drawback
1 => Fixed size
2 => Same data type (primitive arrays)
3 => Memory wastage
4 => Difficult insertion and deletion
5 => No built-in dynamic operations
6 => Searching can be time-consuming
7 => Difficult to increase capacity
Note: In Java, we can overcome many of these limitations by using the Collection Framework, such as ArrayList, LinkedList, 
and Vector.

*/
public class TJ_31_DrawbacksArray {
    public static void main(String[] args) {
        
    }
    
}
