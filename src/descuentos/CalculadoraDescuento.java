package descuentos;

/** Interfaz funcional (UNIDAD II): recibe el total y devuelve el total final con descuento. */
@FunctionalInterface
public interface CalculadoraDescuento {
    double calcular(double total);
}
