/**
 * Representa un triángulo con tres lados. Extiende GeometricObject.
 */
public class Triangle extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;

    /** Constructor sin argumentos: triángulo por defecto con lados 1.0 */
    public Triangle() {
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    /**
     * Constructor con lados especificados.
     * @throws IllegalTriangleException si los lados no cumplen la regla
     */
    public Triangle(double side1, double side2, double side3) throws IllegalTriangleException {
        // Validación de lados positivos y desigualdad triangular
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new IllegalTriangleException("Los lados deben ser positivos.");
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new IllegalTriangleException(
                    "La suma de dos lados debe ser mayor que el tercero para todos los pares.");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Métodos de acceso
    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }

    /** Calcula el área usando la fórmula de Herón */
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    /** Calcula el perímetro */
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    /** Representación en cadena del triángulo */
    @Override
    public String toString() {
        return "Triangulo: side1 = " + side1 + " side2 = " + side2 + " side3 = " + side3;
    }
}
