/**
 * Excepción personalizada para violación de la regla de existencia de un triángulo.
 */
public class IllegalTriangleException extends Exception {
    public IllegalTriangleException(String message) {
        super(message);
    }
}
