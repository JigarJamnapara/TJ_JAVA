public class TJ_32_ArrayOfObject {
    public static void main(String[] args) {
        int nums[] = new int[6];
        nums[0] = 4;
        nums[1] = 3;
        nums[2] = 5;
        nums[3] = 7;

        System.out.println("----------");
         for (int i=0; i<nums.length; i++){
            System.out.print(nums[i]); // 435700
        }
         System.out.println("----------");
         
        for (int i=0; i<6; i++){
            System.out.print(nums[i]); // 435700
        }

        System.out.println("----------");
         for (int i=0; i<nums.length; i++){
            System.out.print(nums[i]); // 435700
        }
    }
}
