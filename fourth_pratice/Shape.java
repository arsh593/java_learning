import java.util.Objects;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract double area();

    @Override
    public String toString() {
        return getName() + ": " + area();
    }

    public static void main(String[] args) {
        Shape first = new Rectangle("Прямоугольник",3, 4);
        Shape second = new RightTriangle("Треугольник", 3, 4);
        Shape[] shapes = {first, second};
        for (int i = 0; i < shapes.length; i++) {
            Shape shape = shapes[i];
            System.out.println(shape.getName() + ": " + shape.area());
        }
        System.out.println(first.toString());
        Shape same = new Rectangle("копия", 3, 4);
        Shape different = new Rectangle("Другой", 2, 6);
        System.out.println(first.equals(same));
        System.out.println(first.hashCode() == same.hashCode());
        System.out.println(first.equals(different));
        System.out.println(first.equals(second));
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(String name, double length, double width) {
        super(name);
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Длина и ширина должны быть больше нуля");
        }
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Rectangle rectangle)) {
            return false;
        }
        return Double.compare(this.length, rectangle.length) == 0
                && Double.compare(this.width, rectangle.width) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(length, width);
    }
}

class RightTriangle extends Shape {
    private double legA;
    private double legB;

    public RightTriangle(String name, double legA, double legB) {
        super(name);
        if (legA <= 0 || legB <= 0) {
            throw new IllegalArgumentException("Оба кактета должны быть больше нуля");
        }
        this.legA = legA;
        this.legB = legB;
    }

    @Override
    public double area() {
        return legA * legB / 2;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof RightTriangle rightTriangle)) {
            return false;
        }
        return Double.compare(this.legA, rightTriangle.legA) == 0
                && Double.compare(this.legB, rightTriangle.legB) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(legA, legB);
    }
}