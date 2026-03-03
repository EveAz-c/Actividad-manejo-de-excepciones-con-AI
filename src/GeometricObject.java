/**
 * Clase base que representa un objeto geométrico con color y relleno.
 */
public class GeometricObject {
    private String color;
    private boolean filled;

    /** Constructor por defecto: color blanco y sin relleno */
    public GeometricObject() {
        this.color = "white";
        this.filled = false;
    }

    /** Constructor con parámetros */
    public GeometricObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }
}
