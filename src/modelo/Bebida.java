package modelo;

public class Bebida extends Producto {
    private final int mililitros;

    public Bebida(String nombre, double precio, int mililitros) {
        super(nombre, precio);
        this.mililitros = mililitros;
    }

    public int getMililitros() { return mililitros; }

    @Override
    public String getCategoria() { return "Bebida " + mililitros + " ml"; }
}
