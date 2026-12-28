package Access_Modifiers;

/* Accessible from any package if the class itself is accessible. */
class A {

    public int a = 10;

    public void show() {
        System.out.println("Public Method");
    }
}

public class TJ_54_Access_Modifiers_Public {
    
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
    }
}
