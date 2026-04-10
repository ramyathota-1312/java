interface Shape {
    double area();
}

class Rectangle implements Shape {

    int length, breadth;

    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    public double area() {
        return length * breadth;
    }
}

class Triangle implements Shape {

    int base, height;

    Triangle(int b, int h) {
        base = b;
        height = h;
    }

    public double area() {
        return 1/2 * base * height;
    }
}

public class Demoooo {
    public static void main(String args[]) {

        Shape s;
        s = new Rectangle(10,5);
        System.out.println("Area = " + s.area());

        s = new Triangle(10,5);
        System.out.println("Area = " + s.area());
    }
}
