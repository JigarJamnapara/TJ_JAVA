
/*
 * TOPIC: Wrapper Class in Java
 *
 * 1. Wrapper Class:
 *    Wrapper classes convert primitive data types into objects.
 *
 *    Example:
 *    int     -> Integer
 *    char    -> Character
 *    double  -> Double
 *    float   -> Float
 *    long    -> Long
 *    boolean -> Boolean
 *
 * 2. Boxing:
 *    Converting a primitive data type into its corresponding
 *    Wrapper class object.
 *
 *    Example:
 *    int num = 7;
 *    Integer numWrapper = Integer.valueOf(num);
 *
 * 3. Unboxing:
 *    Converting a Wrapper class object back into
 *    its corresponding primitive data type.
 *
 *    Example:
 *    Integer numWrapper = 7;
 *    int num = numWrapper.intValue();
 *
 * 4. Why Wrapper Classes?
 *    - To use primitive values as objects.
 *    - Collections like ArrayList work with objects, not primitives.
 *    - Wrapper classes provide useful methods for conversion.
 */

public class TJ_60_Wrapper_Class {

    public static void main(String[] args) {

        // ==========================================
        // 1. Primitive Data Type
        // ==========================================

        // Declaring an int variable.
        // int is a primitive data type, not an object.
        int num = 7;


        // ==========================================
        // 2. Boxing (Primitive -> Wrapper Object)
        // ==========================================

        // Boxing: Converting primitive int into Integer object.
        //
        // Integer.valueOf() converts the primitive int
        // value into an Integer object.
        //
        // Example:
        // int num = 7;
        // Integer numWrapper = Integer.valueOf(num);
        //
        // Here, numWrapper stores the value 7 as an object.
        Integer numWrapper = Integer.valueOf(num);


        // ==========================================
        // 3. Unboxing (Wrapper Object -> Primitive)
        // ==========================================

        // Unboxing: Converting Integer object back into int.
        //
        // intValue() returns the primitive int value
        // from the Integer object.
        //
        // Example:
        // Integer numWrapper = 7;
        // int unboxedNum = numWrapper.intValue();
        //
        // Here, unboxedNum stores the primitive value 7.
        int unboxedNum = numWrapper.intValue();


        // ==========================================
        // 4. Printing Values
        // ==========================================

        // Original primitive int value.
        System.out.println("Original int: " + num);

        // Integer Wrapper object value.
        System.out.println("Wrapped Integer: " + numWrapper);

        // Primitive int value after unboxing.
        System.out.println("Unboxed int: " + unboxedNum);

    }
}
/*
Expected Output
Original int: 7
Wrapped Integer: 7
Unboxed int: 7
==========================================================
Understanding Boxing and Unboxing
1. Boxing (Primitive → Object)
7-int-Primitive  ==Boxing==> 7-Integer-Object
# Integer.valueOf(num)
------------------------------------------------
2. Unboxing (Object → Primitive)
7-Integer-Object ==Unboxing==> 7-int-Primitive
# numWrapper.intValue()

==========================================
Important: Autoboxing and Auto-unboxing
Java can perform Boxing and Unboxing automatically.
---------------------------------------
int a = 10;
// Autoboxing: int -> Integer automatically
Integer b = a;
// Auto-unboxing: Integer -> int automatically
int c = b;
---------------------------------------
Concept	      +++ Conversion	+++ Method
Boxing	      +++ int → Integer	+++ Integer.valueOf()
Unboxing      +++ Integer → int	+++ intValue()
Autoboxing    +++ int → Integer	+++ Automatic
Auto-unboxing +++ Integer → int	+++ Automatic
===================================================
Real-world example: ArrayList cannot store primitive int directly, 
so Java uses the Integer Wrapper class.
--------------------------------------------
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(10); // Autoboxing
int value = numbers.get(0); // Auto-unboxing

Interview tip: Remember that all eight primitive data types have corresponding
 Wrapper classes. Wrapper objects can also hold null, whereas primitive variables 
 cannot.
*/