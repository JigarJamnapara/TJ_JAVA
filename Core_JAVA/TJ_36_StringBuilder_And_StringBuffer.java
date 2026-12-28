
/*
    Difference between StringBuffer and StringBuilder:

    1. StringBuffer:
       - Mutable (we can change the original content).
       - Thread-safe because its methods are synchronized.
       - Slower than StringBuilder in many single-threaded situations.
       - Used when multiple threads need to modify the same object safely.

    2. StringBuilder:
       - Mutable (we can change the original content).
       - Not thread-safe (methods are not synchronized).
       - Generally faster than StringBuffer.
       - Used in single-threaded applications.

    Example:

    StringBuffer sb = new StringBuffer("Java");
    sb.append(" Programming");
    Output: Java Programming

    StringBuilder sb = new StringBuilder("Java");
    sb.append(" Programming");
    Output: Java Programming

    Both are mutable, but their thread-safety differs.
*/


public class TJ_36_StringBuilder_And_StringBuffer {

    public static void main(String[] args) {

        // -----------------------------------------
        // 1. DEFAULT CAPACITY AND LENGTH
        // -----------------------------------------

        // Creating an empty StringBuffer object.
        StringBuffer sb = new StringBuffer();

        // capacity() returns the total available character capacity.
        // Default capacity = 16
        System.out.println(sb.capacity()); // Output: 16

        // length() returns the number of characters currently stored.
        // Currently StringBuffer is empty.
        System.out.println(sb.length()); // Output: 0


        // -----------------------------------------
        // 2. CAPACITY AND LENGTH WITH INITIAL VALUE
        // -----------------------------------------

        // Creating StringBuffer with initial String "Johan".
        StringBuffer sb1 = new StringBuffer("Johan");

        // Default capacity formula:
        // Initial String length + 16
        // 5 + 16 = 21
        System.out.println(sb1.capacity()); // Output: 21

        // length() returns actual characters.
        System.out.println(sb1.length()); // Output: 5


        // -----------------------------------------
        // 3. append() METHOD
        // -----------------------------------------

        // Creating StringBuffer with value "Johan".
        StringBuffer sb2 = new StringBuffer("Johan");

        // append() adds new text at the end.
        // It modifies the existing StringBuffer object.
        sb2.append(" Deo");

        System.out.println(sb2);
        // Output: Johan Deo


        // -----------------------------------------
        // 4. deleteCharAt() METHOD
        // -----------------------------------------

        // deleteCharAt(index) removes a character
        // from the specified index.
        //
        // Johan Deo
        // 012345678
        //
        // Index 2 = 'h'
        // After deleting 'h' = Joan Deo

        sb2.deleteCharAt(2);

        System.out.println(sb2);
        // Output: Joan Deo


        // -----------------------------------------
        // 5. insert() METHOD
        // -----------------------------------------

        // insert(index, value) inserts text at a given index.
        // Here, "JAVA " is inserted at index 0.
        //
        // Before: Joan Deo
        // After:  JAVA Joan Deo

        sb2.insert(0, "JAVA ");

        System.out.println(sb2);
        // Output: JAVA Joan Deo


        // -----------------------------------------
        // 6. setLength() METHOD
        // -----------------------------------------

        // setLength() changes the actual length of StringBuffer.
        //
        // Current content: JAVA Joan Deo
        // Current length: 13
        //
        // Setting length to 30:
        // - Existing characters remain unchanged.
        // - Additional positions are filled with null characters ('\0').
        // - If length is reduced, extra characters are removed.

        sb2.setLength(30);

        System.out.println(sb2.length());
        // Output: 30


        // -----------------------------------------
        // 7. ensureCapacity() METHOD
        // -----------------------------------------

        // ensureCapacity() ensures that the capacity
        // is at least the specified minimum.
        //
        // Here, minimum capacity = 100.
        // If current capacity is less than 100,
        // Java increases the capacity.
        // It does not change the actual String length.

        sb2.ensureCapacity(100);

        System.out.println(sb2.capacity());
        // Output: At least 100

    }
}

/*

1. Difference between StringBuffer and StringBuilder
Feature                   StringBuffer              StringBuilder
Mutable                     Yes                     Yes
Thread-safe                 Yes                     No
Synchronized                Yes                     No
Performance                 Generally slower        Generally faster
Introduced                  Java 1.0                Java 1.5

2. Important methods with examples
Method                   Purpose                               Example
capacity()               Returns available capacity            sb.capacity()
length()                 Returns current character count       sb.length()
append()                 Adds characters at the end            sb.append(" Java")
deleteCharAt()           Deletes character at index            sb.deleteCharAt(2)
insert()                 Inserts characters at index           sb.insert(0, "Java ")
setLength()              Changes actual length                 sb.setLength(30)
ensureCapacity()         Ensures minimum capacity              sb.ensureCapacity(100)
reverse()                Reverses characters                   sb.reverse()
replace()                Replaces a portion                    sb.replace(0, 4, "Java")

Remember:
String = Immutable.
StringBuffer = Mutable + Thread-safe.
StringBuilder = Mutable + Not thread-safe.
Prefer StringBuilder for ordinary single-threaded String modifications.
Use StringBuffer when synchronized access to a shared mutable buffer is needed.

*/