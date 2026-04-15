package fourPillers.absrtactionInterface;

public class Cat extends Animal {

    @Override
    protected void walk() {
        System.out.println("Cat is Walking...");
    }

    Cat() {
        System.out.println("Cat class default cons");
    }

    Cat(int legs, int head) {
        super(legs, head);
        System.out.println("Cat Param");
    }

    public static void staticMethod() {
        System.out.println("Cat Class static method");
    }

    // cannot override the static final method of parent class
    // public static final void staticFinal() {
    // System.out.println("Cat Class static final method");
    // }

    public static void main(String[] args) {
        // Cat cat = new Cat();
        // cat.details();
        // // Animal cat = new Cat();

        // Cat cat2 = new Cat(4, 1);
        // cat2.details();

        // cat.walk();
        // cat2.walk();

        // Animal cat3 = new Cat();
        // cat3.walk();

        Animal.staticMethod();
        Cat.staticMethod();

        Animal.staticFinal();
        Cat.staticFinal();
    }

}
