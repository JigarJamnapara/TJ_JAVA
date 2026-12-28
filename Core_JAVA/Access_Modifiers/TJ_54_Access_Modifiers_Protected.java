package Access_Modifiers;

/*Accessible within the same package and through inheritance in another package. */
class A {

    protected int a = 10;

    protected void show() {
        System.out.println("Protected Method");
    }
}


public class TJ_54_Access_Modifiers_Protected {
    public static void main(String[] args) {
        
         A obj = new A();
        obj.show();

    }
}
