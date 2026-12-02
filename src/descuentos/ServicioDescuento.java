package descuentos;

import java.util.ArrayList;
import java.util.List;

/** Modelo/lógica de negocio. No conoce la interfaz gráfica (bajo acoplamiento). */
public class ServicioDescuento {
    private final List<ReglaDescuento> reglas = new ArrayList<>();

    public void agregarRegla(ReglaDescuento regla) {
        reglas.add(regla);
    }

    /** Aplica todas las reglas registradas en orden. */
    public double calcularTotalFinal(double total) {
        if (total < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo.");
        }
        double resultado = total;
        for (ReglaDescuento regla : reglas) {
            resultado = regla.aplicar(resultado);
        }
        return resultado;
    }
}
