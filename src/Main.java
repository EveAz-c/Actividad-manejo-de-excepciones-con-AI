import java.util.Scanner;

/**
 * Programa que solicita al usuario los tres lados, el color y si está relleno,
 * crea un objeto Triangle y muestra su área, perímetro, color y estado de relleno.
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            // Entrada de los tres lados
            System.out.print("Ingrese el lado 1: ");
            double lado1 = input.nextDouble();
            System.out.print("Ingrese el lado 2: ");
            double lado2 = input.nextDouble();
            System.out.print("Ingrese el lado 3: ");
            double lado3 = input.nextDouble();

            // Crear el triángulo (puede lanzar IllegalTriangleException)
            Triangle triangulo = new Triangle(lado1, lado2, lado3);

            // Entrada de color y relleno
            System.out.print("Ingrese el color: ");
            String color = input.next();
            System.out.print("¿Está relleno? (true/false): ");
            boolean relleno = input.nextBoolean();

            // Establecer propiedades heredadas
            triangulo.setColor(color);
            triangulo.setFilled(relleno);

            // Mostrar resultados
            System.out.println("\n--- Datos del triángulo ---");
            System.out.println(triangulo.toString());
            System.out.printf("Área: %.2f\n", triangulo.getArea());
            System.out.printf("Perímetro: %.2f\n", triangulo.getPerimeter());
            System.out.println("Color: " + triangulo.getColor());
            System.out.println("Relleno: " + triangulo.isFilled());

        } catch (IllegalTriangleException e) {
            System.out.println("Error al crear el triángulo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error de entrada: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
