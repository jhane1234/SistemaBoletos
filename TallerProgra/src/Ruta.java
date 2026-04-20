package app;

public class Ruta {
    String nombre;
    double precio;
    int vendidos;

    public Ruta(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.vendidos = 0;
    }

    public int getRestantes() {
        return 20 - vendidos;
    }
}