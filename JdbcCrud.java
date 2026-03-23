// Abstract class — find areas of different shapes
// abstract class cannot be instantiated — must be subclassed
public class ShapeArea {

    abstract static class Shape {
        abstract double area();   // abstract method — no body, must be overridden

        void display() {
            System.out.println(getClass().getSimpleName() + " area: " + area());
        }
    }

    static class Circle extends Shape {
        double radius;
        Circle(double r) { this.radius = r; }

        @Override
        double area() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        double length, width;
        Rectangle(double l, double w) { this.length = l; this.width = w; }

        @Override
        double area() { return length * width; }
    }

    static class Triangle extends Shape {
        double base, height;
        Triangle(double b, double h) { this.base = b; this.height = h; }

        @Override
        double area() { return 0.5 * base * height; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 8)
        };

        for (Shape s : shapes) s.display();
    }
}