import java.util.Objects;

public class RightTriangle extends Shape {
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
