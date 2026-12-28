public class TJ_301_3D_Array {
    public static void main(String[] args) {

        // Creating a 3D array: 3 rows, 4 columns, 5 elements
        int nums[][][] = new int[3][4][5];

        // Outer loop: 3 blocks
        for (int i = 0; i < nums.length; i++) {

            // Middle loop: 4 rows
            for (int j = 0; j < nums[i].length; j++) {

                // Inner loop: 5 columns
                for (int k = 0; k < nums[i][j].length; k++) {

                    // Assigning random values from 0 to 9
                    nums[i][j][k] = (int)(Math.random() * 10);

                    // Printing array elements
                    System.out.print(nums[i][j][k] + " ");
                }

                System.out.println();
            }

            System.out.println("---------");
        }
    }
}

/*
int nums[][][] = new int[3][4][5];

nums.length → 3 blocks
nums[i].length → 4 rows
nums[i][j].length → 5 columns

*/