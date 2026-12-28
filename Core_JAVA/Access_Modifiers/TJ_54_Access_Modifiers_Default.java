package Access_Modifiers;

/*
When we don't write any access modifier, Java considers it default (package-private).

Accessible only within the same package.

*/
class A {

    int a = 10;

    void show() {
        System.out.println("Default Method");
    }
}


public class TJ_54_Access_Modifiers_Default {
    public static void main(String[] args) {
         A obj = new A();
        obj.show();
    }
}

/*
4. Important difference: Class and Access Modifiers
Class type                Allowed modifiers
Top-level class           public, default
Inner class               public, private, protected, default

Remember: A top-level class cannot be declared private or protected.
========================================================================================
5. Real-life example
Think about a bank account:
1) public → Account information that can be accessed publicly.
2) private → Account PIN, accessible only inside the account class.
3) protected → Information shared with related classes through inheritance.
4) default → Information accessible within the same package.
========================================================================================
6. Interview points to remember
1) private provides the highest level of restriction.
2) public provides the widest accessibility.
3) Default means no access modifier is specified.
4) Protected supports inheritance across packages.
5) Access modifiers help implement encapsulation and data security.

Remember
=> Public = Everywhere
=> Private = Same class only
=> Protected = Same package + Subclass access
=> Default = Same package only

*/