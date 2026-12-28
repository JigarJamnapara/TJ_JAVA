class Calculator {

    // Instance variable
    // Stored inside Heap Memory (as part of the object)
    int num = 5;

    // Method
    public int add(int n1, int n2) {

        // n1 and n2 are local variables (parameters)
        // They are stored in the method's Stack Frame

        return n1 + n2;
    }
}

public class TJ_26_StackHeap {

    public static void main(String[] args) {

        // Local variable
        // data = 10 is stored in main() Stack Frame
        int data = 10;

        // obj is a reference variable stored in Stack Frame
        // new Calculator() creates an object in Heap Memory
        // Object contains instance variable num = 5
        Calculator obj = new Calculator();

        // obj1 is another reference variable in Stack Frame
        // Creates another independent object in Heap Memory
        Calculator obj1 = new Calculator();

        // add(4, 3) calls the add() method
        // n1 = 4 and n2 = 3 are stored in add() Stack Frame
        // Returns 7 and stores it in r1
        int r1 = obj.add(4, 3);

        // Prints num of the first object
        System.out.println(obj.num);

        // Prints num of the second object
        System.out.println(obj1.num);
    }
}

/*
Remember these three concepts:
Stack: Stores method execution frames and local variables.
Heap: Stores objects and their instance fields.
Method Area: Stores class-level information, including method bytecode.
*/