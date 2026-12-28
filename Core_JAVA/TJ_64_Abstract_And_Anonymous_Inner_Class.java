abstract class A{
    public abstract void show();
}

class B extends A {
    @Override
    public void show() {
        System.out.println("In B show");
    }
}


abstract class C{
    public abstract void show();
    public abstract void config();
}



public class TJ_64_Abstract_And_Anonymous_Inner_Class {
    public static void main(String[] args) {
        A a1 = new B();
        a1.show();


        C c2 = new C() {
            @Override
            public void show() {
                System.out.println("In anonymous inner class show");
            }

            @Override
            public void config() {
                System.out.println("In anonymous inner class config");
            }
        };
        c2.show();
        c2.config();
    }
}
