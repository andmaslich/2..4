public class main2 {

    interface Shape {
        String getFillColor();
        String getBorderColor();

        double getPerimeter();
        double getArea();

        default void printInfo() {
            System.out.printf("%-11s | периметр = %8.2f | площадь = %9.2f | заливка: %-10s | граница: %s%n",
                    getClass().getSimpleName(), getPerimeter(), getArea(),
                    getFillColor(), getBorderColor());
        }
    }

    interface Polygon extends Shape {
        double[][] getVertices();

        @Override
        default double getPerimeter() {
            double[][] v = getVertices();
            double p = 0;
            for (int i = 0; i < v.length; i++) {
                double dx = v[i][0] - v[(i + 1) % v.length][0];
                double dy = v[i][1] - v[(i + 1) % v.length][1];
                p += Math.sqrt(dx * dx + dy * dy);
            }
            return p;
        }

        @Override
        default double getArea() {
            double[][] v = getVertices();
            double s = 0;
            for (int i = 0; i < v.length; i++) {
                int j = (i + 1) % v.length;
                s += v[i][0] * v[j][1] - v[j][0] * v[i][1];
            }
            return Math.abs(s) / 2;
        }
    }

    static class Circle implements Shape {
        private final double radius;

        Circle(double radius) { this.radius = radius; }

        @Override public double getPerimeter() { return 2 * Math.PI * radius; }
        @Override public double getArea()      { return Math.PI * radius * radius; }
        @Override public String getFillColor()   { return "красный"; }
        @Override public String getBorderColor() { return "тёмно-красный"; }
    }

    static class Rectangle implements Polygon {
        private final double width, height;

        Rectangle(double width, double height) { this.width = width; this.height = height; }

        @Override
        public double[][] getVertices() {
            return new double[][] {{0, 0}, {width, 0}, {width, height}, {0, height}};
        }
        @Override public String getFillColor()   { return "жёлтый"; }
        @Override public String getBorderColor() { return "синий"; }
    }

    static class Triangle implements Polygon {
        private final double[][] vertices;

        Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
            vertices = new double[][] {{x1, y1}, {x2, y2}, {x3, y3}};
        }

        @Override public double[][] getVertices()   { return vertices; }
        @Override public String getFillColor()      { return "зелёный"; }
        @Override public String getBorderColor()    { return "оранжевый"; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Triangle(0, 0, 4, 0, 0, 3)
        };
        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}
