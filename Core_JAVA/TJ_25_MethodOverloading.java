class Calculator{

    public int add(int n1, int n2){
        int  result = n1+n2;
        return result;

        //return n1 + n2;
    }

    //Same method name but different parameters 
    public int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }

    //Same parameters but different methodname

    public int add1(int n1, int n2){
        return n1+n2;
    }

    //Same parameters and same method name but different type of parameters

    public double add(double n1, double n2){
        return n1+n2;
    }


}


public class TJ_25_MethodOverloading {

    public static void main(String[] args) {
        
        Calculator obj = new Calculator();

        int r1 = obj.add(1,2);
        int r2 = obj.add(1,2,3);
        int r3 = obj.add1(3,4);
        double r4 = obj.add(5,6);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println(r4);
    }
    
}
