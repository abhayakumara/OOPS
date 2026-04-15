package fourPillers.absrtactionInterface;

public abstract class Animal {
    int legs;
    int head;

    protected abstract void walk();

    Animal() {
        System.out.println("Animal class default cons");
    }

    Animal(int legs, int head) {
        this.legs = legs;
        this.head = head;
    }

    public void details() {
        System.out.println("Animal has " + legs + " legs and " + head + " head(s) ");
    }

    public static void staticMethod() {
        System.out.println("Animal class static method");
    }

    public static final void staticFinal() {
        System.out.println("Animal class static final method");
    }
}
