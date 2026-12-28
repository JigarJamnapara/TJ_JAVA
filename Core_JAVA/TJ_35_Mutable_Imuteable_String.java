
/*
    Mutable String = A String/object whose value can be changed.
    Immutable String = A String/object whose original value cannot be changed.

    IMPORTANT:
    String is IMMUTABLE by default in Java.

    Example:
    String name = "John";
    name = name + " Deo";

    Here, the original String "John" is not changed.
    A new String "John Deo" is created.


4. Mutable vs Immutable
String             Mutable?
String             Immutable
StringBuilder      Mutable
StringBuffer       Mutable


Remember these three points:
String is immutable.
StringBuilder and StringBuffer are mutable.
String literals are stored in the String Pool; objects created using new String() are separate heap objects.
*/


public class TJ_35_Mutable_Imuteable_String {

    public static void main(String[] args) {

        // -----------------------------------------
        // 1. IMMUTABLE STRING
        // -----------------------------------------

        // Creating a String object.
        // String literal is stored in the String Pool.
        String name = "john";

        // Strings are immutable.
        // This statement does not modify the original "john".
        // A new String "john Deo" is created.
        // The name variable now refers to the new String.
        name = name + " Deo";

        System.out.println("Hello " + name);
        // Output: Hello john Deo


        // -----------------------------------------
        // 2. STRING POOL
        // -----------------------------------------

        // Both variables refer to the same String object
        // because the same String literal "will" already exists
        // in the String Pool.

        String s1 = "will";
        String s2 = "will";

        // == compares object references (memory identity),
        // not the actual String content.
        // Both variables refer to the same object.
        System.out.println(s1 == s2);
        // Output: true


        // -----------------------------------------
        // 3. COMPARING STRINGS USING new KEYWORD
        // -----------------------------------------

        // Creating separate String objects using new keyword.
        // These objects are created in heap memory.
        String s3 = new String("Hello");
        String s4 = new String("Hello");

        // == compares references.
        // s3 and s4 refer to different objects.
        System.out.println(s3 == s4);
        // Output: false

        // equals() compares actual String content.
        System.out.println(s3.equals(s4));
        // Output: true


        // -----------------------------------------
        // 4. MUTABLE STRING USING StringBuilder
        // -----------------------------------------

        // StringBuilder is mutable.
        // Its original content can be modified.
        StringBuilder sb = new StringBuilder("John");

        // append() adds text to the existing StringBuilder.
        // It modifies the same object.
        sb.append(" Deo");

        System.out.println(sb);
        // Output: John Deo

    }
}
