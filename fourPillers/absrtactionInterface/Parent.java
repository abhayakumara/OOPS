package fourPillers.absrtactionInterface;

public interface Parent {
    void method1();

    void method2();

    void method3();

    static void staticMethod() {
        System.out.println("Parent Interface Static Method");
    }

    default void defaultMethod() {
        System.out.println("Parent Interface Default Method");
    }
}
