package descuentos;

/**
 * Abstracción del descuento (principio abierto/cerrado, SOLID):
 * se agregan reglas nuevas implementando esta interfaz, sin modificar el código existente.
 */
public interface ReglaDescuento {
    /** Devuelve el total final después de aplicar la regla. */
    double aplicar(double total);

    String descripcion();
}
