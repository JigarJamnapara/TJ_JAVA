
/*
 * Java final keyword:
 *
 * The final keyword is used to restrict modifications.
 *
 * The final keyword can be used with:
 *
 * 1. final variable --> Value cannot be changed.
 * 2. final method   --> Method cannot be overridden.
 * 3. final class    --> Class cannot be inherited.
 */

// ------------------------------------------------
// 1. Normal Parent Class
// ------------------------------------------------

class Calc {

    public void show() {

        System.out.println("Show method of Calc");
    }

    public void add(int a, int b) {

        System.out.println("Addition: " + (a + b));
    }
}

// ------------------------------------------------
// 2. Child Class
// ------------------------------------------------

class AdvCalc extends Calc {

    // Method Overriding:
    // Child class provides its own implementation of show().
    public void show() {

        System.out.println("Show method of AdvCalc");
    }

    // Method Overriding:
    // Child class provides its own implementation of add().
    public void add(int a, int b) {

        System.out.println("Addition: " + (a + b));
    }
}

// ------------------------------------------------
// Main Class
// ------------------------------------------------

public class TJ_57_Final_Keyword {

    public static void main(String[] args) {

        // ----------------------------------------
        // 1. final variable
        // ----------------------------------------

        // Normal variable: Value can be changed.
        int num = 10;
        num = 20; // Allowed because num is not final.

        System.out.println("Value of num: " + num);

        // final variable: Value cannot be changed.
        final int number = 100;

        System.out.println("Value of number: " + number);

        // number = 200;
        // Compilation error because number is final.


        // ----------------------------------------
        // 2. Normal Parent Class Object
        // ----------------------------------------

        Calc cal = new Calc();

        cal.show();
        cal.add(5, 10);

        // Output:
        // Show method of Calc
        // Addition: 15


        // ----------------------------------------
        // 3. Child Class Object
        // ----------------------------------------

        AdvCalc advCal = new AdvCalc();

        advCal.show();
        advCal.add(15, 25);

        // Output:
        // Show method of AdvCalc
        // Addition: 40
    }
}

/*
 * IMPORTANT:
 *
 * To understand final method:
 *
 * public final void show() {
 *     System.out.println("Show method of Calc");
 * }
 *
 * The child class cannot override this method.
 *
 *
 * To understand final class:
 *
 * final class Calc {
 *     // Class implementation
 * }
 *
 * class AdvCalc extends Calc {
 *     // Compilation error:
 *     // Cannot inherit from final class Calc.
 * }
 */

/*
===============================================================================
2. Three uses of the final keyword
A. final variable
A final variable can be assigned only once.
-------------------------------------------
final int num = 100;
System.out.println(num); // 100
// num = 200; // Compilation error
-------------------------------------------
Example: Once you declare a variable as final, you cannot reassign it.
===============================================================================
B. final method
A final method cannot be overridden by its child class.
-------------------------------------------
class Calc {
    public final void show() {
        System.out.println("Show method of Calc");
    }
}

class AdvCalc extends Calc {

    // Compilation error: Cannot override final method.
    // public void show() {
    //     System.out.println("Show method of AdvCalc");
    // }
}
-------------------------------------------
===============================================================================
C. final class
A final class cannot be extended or inherited by another class.
-------------------------------------------
final class Calc {
    public void show() {
        System.out.println("Show method of Calc");
    }
}

// Compilation error: Cannot inherit from final class.
// class AdvCalc extends Calc {
//
// }
-------------------------------------------
Real Java example: The String class in Java is final, so you cannot extend it.
===============================================================================
3. Quick revision table
Keyword	       ++  Purpose	                        Example
final variable ++ Cannot change assigned value	 ++ final int a = 10;
final method   ++ Cannot override method	     ++ final void show()
final class	   ++ Cannot inherit class	         ++ final class Calc
===============================================================================
4. Important interview questions
1. What is the final keyword in Java?
2. What is the difference between final, finally, and finalize()?
3. Can we override a final method?
4. Can we inherit a final class?
5. Can we declare a constructor as final?
6. Can we declare a class as both abstract and final?
Remember: final restricts modification, overriding, or inheritance depending on where 
it is used.

*/