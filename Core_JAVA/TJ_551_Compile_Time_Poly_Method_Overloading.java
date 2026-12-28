/*
Method overloading means creating multiple methods with the same name but different parameters.

Example:

*/

class Calculator {

    // Two integer parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Three integer parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}



public class TJ_551_Compile_Time_Poly_Method_Overloading {
    public static void main(String[] args) {

        //Method calls:
        Calculator obj = new Calculator();

        obj.add(10, 20);       // Calls first method
        obj.add(10, 20, 30);   // Calls second method
        
    }
    
}
/*
Output:

30
60
=======================================================================================================
Important points:
1) Same method name.
2) Different number of parameters OR different parameter types.
3) Return type alone cannot differentiate overloaded methods.
4) Inheritance is not required.


*/