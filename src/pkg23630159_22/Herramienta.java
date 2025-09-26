package pkg23630159_22;

public class Herramienta {

    public int Codigo;
    public String Nombre;
    public String Especificacion;
    public int Existencia;
    public float Precio;
    public Herramienta Hhizquierdo;
    public Herramienta Hderecho;

    public Herramienta() {
    }

    public Herramienta(int Codigo, String Nombre, String Especificacion, int Existencia, float Precio) {
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.Especificacion = Especificacion;
        this.Existencia = Existencia;
        this.Precio = Precio;
        this.Hderecho = null;
        this.Hhizquierdo = null;
    }

    public String toString() {
        return String.format("%-10d %-20s %-12d %-10.2f %-25s", Codigo, Nombre, Existencia, Precio, Especificacion);
    }
}
