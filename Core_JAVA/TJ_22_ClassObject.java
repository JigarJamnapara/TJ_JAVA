class Calc{

    public int add(int n1, int n2){
        //System.out.println("Two value sum here");
        //return 0;
            int result = n1+n2;
              return result;  
    }

}




public class TJ_22_ClassObject {
    public static void main(String[] args) {

         int num1= 4;
         int num2=5;

        // int result = num1+num2;
        // System.out.println(result);
        Calc cal = new Calc();

        //int result = cal.add(10,20);
        int addition = cal.add(num1, num2);
        System.out.println(addition);
        
    }
}


//Object oriented programming
//Object - Properties and Behaviours


//Class 
