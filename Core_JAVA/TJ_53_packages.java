/*
Below is your code with detailed comments and examples explaining Packages in Java, including how to create, import and use packages.

1. What is a Package in Java?
A package in Java is a collection of related classes, interfaces and sub-packages.

Why do we use packages?

To organize Java classes.

To avoid class name conflicts.

To make code reusable.

To provide access protection.

2. Code with comments and examples

*/


/*
 * Topic: Packages in Java
 *
 * A package is used to group related classes.
 *
 * Example:
 * java.util
 * java.lang
 * java.io
 *
 * We can also create our own packages.
 */

public class TJ_53_packages {

    public static void main(String[] args) {

        // Example 1: Using a built-in Java package

        // Scanner belongs to java.util package.
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello " + name);

        sc.close();

        // Example 2: Using Math class
        // Math belongs to java.lang package.
        // java.lang is imported automatically.

        int result = Math.max(10, 20);

        System.out.println("Maximum number: " + result);

    }
}

/*
3. Types of Packages in Java
There are mainly two types of packages:
1. Built-in Packages :- Packages already provided by Java.
=> java.lang
=> java.util
=> java.io
=> java.sql

2. User-defined Packages :- Packages created by programmers.
=> mypack
=> student
=> com.example
============================================================================================
4. Example: Creating your own package
Let's create a package named mypack.

Step 1: Create a class inside the package
File: A.java

package mypack;  // Creating a user-defined package

public class A {

    public void show() {
        System.out.println("Hello from Package A");
    }
}

Step 2: Create another class to use the package
File: TJ_53_packages.java
import mypack.A;  // Importing class A from mypack

public class TJ_53_packages {

    public static void main(String[] args) {

        // Creating object of class A
        A obj = new A();

        // Calling show() method of class A
        obj.show();
    }
}
-------------------------------------------------------------------------------
Output:
Hello from Package A
============================================================================================
5. Package folder structure
Your project will look like this:

JavaProject
  mypack
    A.java
TJ_53_packages.java
============================================================================================
6. Important package statements
Statement                          Meaning
package mypack;                    Creates/declares a package.
import mypack.A;                   Imports class A.
import mypack.*;                   Imports accessible types from mypack.
java.util.Scanner                  Uses Scanner with its fully qualified name.
============================================================================================
7. Important rules to remember
1) The package declaration must be the first statement in a Java source file (before imports and class declarations).
2) An import statement comes after the package declaration and before the class declaration.
3) If no package is declared, the class belongs to the unnamed package.
4) java.lang is automatically imported.
5) import packageName.* imports accessible types directly inside that package, not its sub-packages.
6) Classes from another package must have appropriate access modifiers to be accessible.

Interview tip
=> Package = Group of related classes and interfaces.
=> Remember these three keywords/concepts:
1) package → Create or declare a package.
2) import → Use a class from another package.
3) public → Make a class or member accessible from other packages (subject to other access rules).


*/
