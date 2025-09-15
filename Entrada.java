package teatromoro3;

public class Entrada {

    int numero;
    String ubicacion;
    String tipoCliente;
    double precio;

    public Entrada(int numero, String ubicacion, String tipoCliente, double precio) {
        this.numero = numero;
        this.ubicacion = ubicacion;
        this.tipoCliente = tipoCliente;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "#" + numero + " | Ubicacion: " + ubicacion + " | Tipo de cliente: " + tipoCliente + " | Precio: $" + precio;
    }
}
