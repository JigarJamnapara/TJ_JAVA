public class TJ_30_Jagged_Array {
    public static void main(String[] args) {

        // Jagged Array:
        // An array in which each row can have a different number of columns.

        // Declaration and initialization of jagged array
        int arr[][] = new int[3][];

        // Creating different sizes of columns for each row
        arr[0] = new int[2]; // First row has 2 elements
        arr[1] = new int[3]; // Second row has 3 elements
        arr[2] = new int[4]; // Third row has 4 elements

        // Assigning values to the array
        arr[0][0] = 10;
        arr[0][1] = 20;

        arr[1][0] = 30;
        arr[1][1] = 40;
        arr[1][2] = 50;

        arr[2][0] = 60;
        arr[2][1] = 70;
        arr[2][2] = 80;
        arr[2][3] = 90;

        // Printing jagged array using nested for loop
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}

/*
Important points to remember
int arr[][] = new int[3][]; → Creates 3 rows.

arr[0] = new int[2]; → First row contains 2 columns.

arr[1] = new int[3]; → Second row contains 3 columns.

arr[2] = new int[4]; → Third row contains 4 columns.

arr.length → Returns the number of rows.

arr[i].length → Returns the number of elements in a particular row.


*/