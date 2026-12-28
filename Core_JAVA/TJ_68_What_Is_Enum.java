
// Enum is a special data type in Java.
// It is used to define a fixed set of constants.
// By default, enum constants are public, static, and final.

enum Status {
    Running, Failed, Pending, Success;
}

public class TJ_68_What_Is_Enum {

    public static void main(String[] args) {

        // Creating enum variables and assigning enum constants.
        // We can access enum constants using the enum name.

        Status s = Status.Running;
        Status s1 = Status.Failed;
        Status s2 = Status.Pending;
        Status s3 = Status.Success;

        // Printing enum constants.
        // Java prints the name of the enum constant.

        System.out.println("Display enum values:");
        System.out.println(s);   // Running
        System.out.println(s1);  // Failed
        System.out.println(s2);  // Pending
        System.out.println(s3);  // Success

        // ordinal() method:
        // Returns the index position of an enum constant.
        // Index starts from 0, not 1.
        // Running = 0, Failed = 1, Pending = 2, Success = 3.

        System.out.println("\nDisplay output using ordinal() method");

        System.out.println(s.ordinal());   // 0
        System.out.println(s1.ordinal());  // 1
        System.out.println(s2.ordinal());  // 2
        System.out.println(s3.ordinal());  // 3

        // values() method:
        // Returns an array containing all enum constants
        // in the order in which they are declared.

        System.out.println("\nDisplay output using values() method");

        Status[] ss = Status.values();

        System.out.println(ss[0]);  // Running
        System.out.println(ss[1]);  // Failed
        System.out.println(ss[2]);  // Pending
        System.out.println(ss[3]);  // Success

        // For-each loop:
        // Iterates through all enum constants in the array.
        // sa represents each enum constant one by one.

        System.out.println("\nDisplay output using for-each loop");

        for (Status sa : ss) {

            // Prints enum constant name and its index position.
            System.out.println(sa + " " + sa.ordinal());
        }
    }
}
/*
Expected Output
Display enum values:
Running
Failed
Pending
Success

Display output using ordinal() method
0
1
2
3

Display output using values() method
Running
Failed
Pending
Success

Display output using for-each loop
Running 0
Failed 1
Pending 2
Success 3
============================================================================
Important concepts to remember
Concept	===> Explanation
enum	===> Defines a fixed set of constants.
Status.Running	===> Accesses an enum constant.
ordinal()	===> Returns the zero-based index position.
values()	===> Returns an array of all enum constants.
for-each	===> Iterates through all enum constants.

Important interview questions
1. What is an enum in Java?
An enum is a special Java data type used to define a fixed collection of constants.

2. What is the difference between values() and ordinal()?
- values() returns all enum constants in an array.
- ordinal() returns the index position of a particular enum constant.
3. Can we use a switch statement with enum?
Yes. Java supports enum values in switch statements.

4. Does enum indexing start from 0 or 1?
It starts from 0.

Practice tip
 Remember that ordinal() depends on declaration order. Avoid using ordinal numbers as 
 permanent database IDs or business codes because changing the enum order changes their 
 ordinal values.
*/