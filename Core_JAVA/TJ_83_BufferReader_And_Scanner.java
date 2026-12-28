
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class TJ_83_BufferReader_And_Scanner {

    public static void main(String[] args) throws IOException {

        // ==========================================
        // 1. Taking input using System.in.read()
        // ==========================================

        System.out.println("Enter a number ");

        // System.in.read() reads only ONE BYTE/CHARACTER.
        // If we enter 5, it reads the character '5'.
        // The ASCII value of character '5' is 53.
        int num = System.in.read();

        System.out.println(num);  // Output: 53

        // Subtracting 48 converts the ASCII value into
        // its corresponding numeric value.
        // ASCII value of '5' = 53
        // 53 - 48 = 5

        System.out.println("Re-enter a number 5 ");
        System.out.println(num - 48);  // Output: 5


        // ==========================================
        // 2. Taking input using BufferedReader
        // ==========================================

        // InputStreamReader converts byte input into characters.
        InputStreamReader in = new InputStreamReader(System.in);

        // BufferedReader reads text efficiently.
        BufferedReader bf = new BufferedReader(in);

        System.out.println("Enter a number for Taking input using BufferedReader ");

        // readLine() reads the complete input as a String.
        // Example: User enters 123
        // readLine() returns "123" (String).

        // Integer.parseInt() converts String into int.
        int nm = Integer.parseInt(bf.readLine());

        System.out.println(nm);  // Example output: 123

        // Closing BufferedReader also closes System.in.
        // So, do not close it before using Scanner below.
        // bf.close();


        // ==========================================
        // 3. Taking input using Scanner
        // ==========================================

        // Scanner is another way to take input from keyboard.
        Scanner sc = new Scanner(System.in);

        // nextInt() directly reads an integer.
        // Example: User enters 100
        // It stores 100 as an int.

        System.out.println("Enter an integer:");
        int i = sc.nextInt();

        System.out.println(i);  // Example output: 100

        // Closing Scanner also closes System.in.
        sc.close();
    }
}
/*
1. Difference between three input methods
Method ===> What it reads ===> Example
System.in.read() ===> One byte ===> 5 → 53
BufferedReader.readLine() ===> Complete line as String ===> "123"
Scanner.nextInt() ===> Integer directly ===> 123
================================================================================================================
2. Important concepts to remember
A. System.in.read()
int num = System.in.read();

If the user enters 5:
=> Actual character: '5'
=> ASCII value: 53
=> Stored value: 53

To convert ASCII digit to its numeric value:
int result = num - 48;
Output: 5
================================================================================================================
B. BufferedReader

BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

int num = Integer.parseInt(bf.readLine());

Example:
1. User enters 250.
2. readLine() returns "250".
3. Integer.parseInt() converts "250" into 250.
================================================================================================================
C. Scanner

Scanner sc = new Scanner(System.in);
int num = sc.nextInt();
Example:
1. User enters 500.
2. nextInt() directly returns integer 500.
================================================================================================================
3. Important interview points
Question ===> Answer
Which method reads one character/byte? ===> System.in.read()
Which method reads a complete line? ===> readLine()
What is the return type of readLine()? ===> String
Why use Integer.parseInt()? ===> To convert String into int
Which class is easier for beginners? ===> Scanner
Which is generally faster for large text input? ===> BufferedReader
Does nextInt() return String? ===> No, it returns int

Important: Don't close BufferedReader before using Scanner on System.in. Closing one closes the underlying input stream, which prevents 
the other from reading. In the corrected example, bf.close() is commented out for this reason.
*/