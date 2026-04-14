public class Box {
    double l;
    double w;
    double h;

    Box() {
        System.out.println("Box Default cons");
        l = -1;
        w = -1;
        h = -1;
    }

    Box(double l, double w, double h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }

    void area() {
        System.out.println("In Box Area");
    }

    void area3() {
        System.out.println("In Box Area 3");
    }

    static void area5() {
        System.out.println("In Box Area 5");
    }

    final void area7() {
        System.out.println("In Box Area 7");
    }
}
