package fourPillers.absrtactionInterface;

public interface GrandParent {
    void grandParentMethod();

    void method3();

    // cannot create default method with same name as parent interface
    // default void defaultMethod() {
    // System.out.println("Grandparent Interface Default Method");
    // }

    static void staticMethod() {
        System.out.println("GrandParent Interface Static Method");
    }

}
