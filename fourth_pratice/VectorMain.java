public class VectorMain {
    public static void main(String[] args) {
        Vector3D first = new Vector3D(1, 2, 3, 3, 3, 7);
        Vector3D second = new Vector3D(10, 20, 30, 13, 22, 31);
        Vector3D sum = first.add(second);

        System.out.printf("Сумма: (%.1f; %.1f; %.1f)%n",
                sum.getDx(), sum.getDy(), sum.getDz());
        System.out.println("Скалярное произведение: " + first.dot(second));

        Vector3D scaled = first.multiply(-2);

        System.out.printf("Умножение на -2: (%.1f; %.1f; %.1f)%n",
                scaled.getDx(), scaled.getDy(), scaled.getDz());
        System.out.printf("Длина первого вектора: %.2f%n", first.length());
    }
}