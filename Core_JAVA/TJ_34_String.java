/*
3. Important String methods
Method          Purpose                 Example  
charAt()        Gets a character        name.charAt(1)
concat()        Joins Strings           name.concat(" Deo")
hashCode()      Returns hash code       name.hashCode()
length()        Returns String length   name.length()
toUpperCase()   Converts to uppercase   name.toUpperCase()
toLowerCase()   Converts to lowercase   name.toLowerCase()


Important points to remember:
1. String is a non-primitive reference type in Java.
2. String is immutable, meaning its original value cannot be changed after creation.
3. concat() returns a new String.
4. String indexing starts from 0.
5. hashCode() returns an integer, not a memory address.
*/
public class TJ_34_String {

    public static void main(String[] args) {

        // String is a non-primitive data type in Java.
        // String is a predefined class in Java.
        // String starts with a capital letter because it is a class name.
        // Example: String, Integer, Double, Boolean

        // Creating a String using String literal
        String st = "India";

        // Printing String value
        System.out.println(st);  // Output: India


        // Creating a String object using new keyword
        // new String() creates an empty String object.
        String name = new String();

        // Assigning a value to the String variable
        name = "Johan";

        System.out.println(name);  // Output: Johan


        // charAt(index) returns the character at the specified index.
        // String indexing starts from 0.
        // J = 0, o = 1, h = 2, a = 3, n = 4

        System.out.println(name.charAt(1));  // Output: o
        System.out.println(name.charAt(2));  // Output: h
        System.out.println(name.charAt(3));  // Output: a


        // concat() joins two Strings together.
        // It returns a new String; it does not change the original String.
        System.out.println(name.concat(" Deo")); // Output: Johan Deo


        // hashCode() returns the hash code (integer value) of a String.
        // Equal Strings have the same hash code.
        System.out.println(name.hashCode()); // Output: 71750779


        // Creating a String object and assigning a value directly.
        String name2 = new String("Will");

        System.out.println("hello " + name2); // Output: hello Will


        // Accessing individual characters using charAt()
        // W = 0, i = 1, l = 2, l = 3

        System.out.println(name2.charAt(1)); // Output: i
        System.out.println(name2.charAt(2)); // Output: l
        System.out.println(name2.charAt(3)); // Output: l


        // Concatenating another String with name.
        System.out.println(name.concat(" Smith")); // Output: Johan Smith


        // Printing hash code of name2
        System.out.println(name2.hashCode()); // Output: 2689

    }
}
