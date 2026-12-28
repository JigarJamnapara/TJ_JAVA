package Access_Modifiers;

/*Private members can only be accessed directly inside the same class. */
class A {

    private int a = 10;

    private void show() {
        System.out.println("Private Method");
    }
}


public class TJ_54_Access_Modifiers_Private {
    public static void main(String[] args) {
        
        A obj = new A();
        obj.show();
    }
}
