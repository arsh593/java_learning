import org.w3c.dom.css.Rect;

import java.util.Objects;

public class Rectangle extends Shape {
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
