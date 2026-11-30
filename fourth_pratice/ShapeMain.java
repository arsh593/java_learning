public class ShapeMain {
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
