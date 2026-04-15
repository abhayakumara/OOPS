package fourPillers.absrtactionInterface;

public class Son implements Parent, GrandParent {

    @Override
    public void method1() {
        System.out.println("Method 1 son implemented");
    }

    @Override
    public void method2() {
        System.out.println("Method 2 son implemented");
    }

    @Override
    public void method3() {
        System.out.println("Method 3 son implemented");
    }

    static void staticMethod() {
        System.out.println("Son Class Static Method");
    }

    public static void main(String[] args) {
        Son son = new Son();
        son.method1();
        son.method2();
        son.method3();

        Parent.staticMethod();
        GrandParent.staticMethod();
        Son.staticMethod();

        son.defaultMethod();
        son.grandParentMethod();
        son.staticMethod();
    }

    @Override
    public void grandParentMethod() {
        System.out.println("Grand Parent method implemented in Son class");
    }

}
