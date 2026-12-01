public class Vector3D {
    private double x1;
    private double y1;
    private double z1;
    private double x2;
    private double y2;
    private double z2;

    public Vector3D(double x1, double y1, double z1, double x2, double y2, double z2) {
        this.x1 = x1;
        this.y1 = y1;
        this.z1 = z1;
        this.x2 = x2;
        this.y2 = y2;
        this.z2 = z2;
    }

    public double getDx() {
        return x2 - x1;
    }
    public double getDy() {
        return y2 - y1;
    }
    public double getDz() {
        return z2 - z1;
    }

    public Vector3D add(Vector3D other) {
        double x = this.getDx() + other.getDx();
        double y = this.getDy() + other.getDy();
        double z = this.getDz() + other.getDz();
        return new Vector3D(x1, y1, z1, x1 + x, y1 + y, z1 + z);
    }

    public double dot(Vector3D other) {
        double productX = this.getDx() * other.getDx();
        double productY = this.getDy() * other.getDy();
        double productZ = this.getDz() * other.getDz();
        double sum = productX + productY + productZ;
        return sum;
    }

    public Vector3D multiply(double factor) {
        double x = getDx() * factor;
        double y = getDy() * factor;
        double z = getDz() * factor;
        return new Vector3D(x1, y1, z1, x1 + x, y1 + y, z1 + z);
    }

    public double length() {
        double x = getDx();
        double y = getDy();
        double z = getDz();
        double sum = x*x + y*y + z*z;
        return Math.sqrt(sum);
    }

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