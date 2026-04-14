public class BoxWeight extends Box {
    double weight;

    BoxWeight() {
        System.out.println("BoxWeight default cons");
        weight = -1;
    }

    BoxWeight(double l, double w, double h, double weight) {
        super(l, w, h);
        this.weight = weight;
    }

    @Override
    void area() {
        System.out.println("In BoxWeight area");
    }

    void area2() {
        System.out.println("In BoxWeight area 2");
    }

    // @Override
    static void area5() {
        System.out.println("In BoxWeight area 5"); // Static methods cannot be overidden
    }

    // // @Override
    // void area7() {
    // System.out.println("In BoxWeight area 7"); // Final methods of super class
    // cannot be overridden by sub class
    // }
}
