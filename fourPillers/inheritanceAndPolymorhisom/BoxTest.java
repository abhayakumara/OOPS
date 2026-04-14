public class BoxTest {
    public static void main(String[] args) {
        // Box box1 = new Box();
        // System.out.println(box1.w);
        // System.out.println(box1.weight); // will give error, cannot access from Box
        // reference

        // Box box2 = new BoxWeight();
        // Box box3 = new BoxWeight(1, 2, 3, 4);

        // box2.weight;
        // box3.weight; // cannot access becasue Box doesn't have weight instance
        // variable

        // Overloading => static poly => early binding => complie time poly
        // method name is same, but it differs in number of params/ return type
        Box box4 = new BoxWeight();
        Box box5 = new BoxWeight(1, 2, 3, 4);

        // Overriding => dynamic poly => late binding => runtime poly
        box4.area(); // => this is supposed to call Box#area method, bcz this method is overridden by
                     // subclass, BoxWeight#area will be called. This happens via dynamic method
                     // dispatch, box4.weight is still not accessable but in case of overidden
                     // methods the subclass method will be called.

        // area2 is specific to BoxWeight
        // box4.area2(); // This will give error, because Box type is parent and cannot
        // access methods
        // which are present in subclasses, something similer to weight attribute

        // BoxWeight box6 = new Box(); // child cannot hold parent, parent can hold
        // child

        BoxWeight box7 = new BoxWeight();
        // BoxWeight is the child, => can access all the parent methods as well as it's
        // own methods
        box7.area();
        box7.area2();
        box7.area3();

        // static methods can be inherited but cannot be overidden
        // Static => depends on class
        // overiding => depends on objects

        // Box box8 = new BoxWeight();
        // box8.area5(); // its a static method, and the convention is to use class name
        // Box.area5() to
        // // call static methods

        // Box box9 = new BoxWeight();
        // Box.area5();

        // BoxWeight.area5(); // BoxWeight is the child of Box and can access the Box's
        // static method, BUT
        // // BoxWeight cannot override the static methods of parent class

        Box box10 = new BoxWeight();
        Box.area5();
        BoxWeight.area5();

        // final keyword can be used => on classes | on methods | on variables
        Box box11 = new Box();
        box11.area7();

        Box box12 = new BoxWeight();
        box12.area7();

        BoxWeight box13 = new BoxWeight();
        box13.area7(); // BoxWeight can call the super class final methods, but cannot override it

    }
}
