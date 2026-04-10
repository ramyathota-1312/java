// Abstract Class
abstract class Shape {
    abstract void area();   // Abstract method
}

// Rectangle Class
class Rectangle extends Shape {
    int length, breadth;

    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }
}

// Circle Class
class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    void area() {
        System.out.println("Area of Circle = " + (3.14 * radius * radius));
    }
}

// Triangle Class
class Triangle extends Shape {
    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    void area() {
        System.out.println("Area of Triangle = " + (0.5 * base * height));
    }
}

// Main Class
public class AbstractShape {
    public static void main(String[] args) {

        Shape r = new Rectangle(10, 5);
        Shape c = new Circle(7);
        Shape t = new Triangle(6, 4);

        r.area();
        c.area();
        t.area();
    }
}