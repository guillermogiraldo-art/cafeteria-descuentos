package descuentos;

/** Regla concreta: si el total supera $10 aplica 15 %; si no, 0 %. La lógica es una expresión lambda. */
public class ReglaPorMonto implements ReglaDescuento {
    private static final double UMBRAL = 10.0;
    private static final double PORCENTAJE = 0.15;

    // Expresión lambda que implementa la interfaz funcional
    private final CalculadoraDescuento calculadora =
            total -> total > UMBRAL ? total - (total * PORCENTAJE) : total;

    @Override
    public double aplicar(double total) {
        return calculadora.calcular(total);
    }

    @Override
    public String descripcion() {
        return "15 % de descuento si el total es mayor a $10";
    }
}
