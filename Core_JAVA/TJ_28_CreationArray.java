public class TJ_28_CreationArray {
    public static void main(String[] args) {
        
        int num[] = {3,7,2,4};
        num[1] = 6;

        int number[] = new int[4];
        number[0] = 4;
        number[1] = 8;
        number[2] = 3;
        number[3] = 9;

        System.out.println(num[0]); //3
        System.out.println(num[1]); //6

         System.out.println(number[0]); //4

        for (int i=0; i<=4; i++ ){
            System.out.println(number[i]); //4,8,3,9
        }
       
    }
}
