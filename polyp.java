interface shape {
    double area();
}

class Rectangle implements shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }
}

class Circle implements shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Triangle implements shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

class ShapeAreaCalculator {
    public double sumAreas(shape[] shapes) {
        double totalArea = 0;
        for (shape s : shapes) {
            totalArea += s.area();
        }
        return totalArea;
    }
}

public class polyp {
    public static void main(String[] args) {
        shape[] shapes = new shape[3];
        shapes[0] = new Rectangle(5, 10);
        shapes[1] = new Circle(7);
        shapes[2] = new Triangle(4, 6);

        ShapeAreaCalculator calculator = new ShapeAreaCalculator();
        double totalArea = calculator.sumAreas(shapes);
        System.out.println("Total area of all shapes: " + totalArea);
    }
}