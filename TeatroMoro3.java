package teatromoro3;

import java.util.ArrayList;
import java.util.Scanner;

public class TeatroMoro3 {

    static int totalEntradasVendidas = 0;
    static double ingresosTotales = 0;
    static int contadorEntradas = 1;

    ArrayList<Entrada> entradasVendidas = new ArrayList<>();
    String nombreTeatro = "Teatro Moro";
    int capacidad = 100;

    double precioVIP = 15000;
    double precioPlatea = 10000;
    double precioGeneral = 5000;

    Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion = -1;
        do {
            System.out.println("\nSistema de venta de entradas del " + nombreTeatro);
            System.out.println("1. Venta de entradas");
            System.out.println("2. Promociones");
            System.out.println("3. Busqueda de entradas");
            System.out.println("4. Eliminacion de entradas");
            System.out.println("5. Mostrar estadisticas");
            System.out.println("0. Salir");

            opcion = leerEnteroValido("Seleccione una opcion (0-5): ", 0, 5);

            switch (opcion) {
                case 1 -> ventaEntrada();
                case 2 -> mostrarPromociones();
                case 3 -> buscarEntrada();
                case 4 -> eliminarEntrada();
                case 5 -> mostrarEstadisticas();
                case 0 -> System.out.println("Gracias por usar el sistema!");
            }
        } while (opcion != 0);
    }

    public void ventaEntrada() {
        String ubicacion, tipoCliente;
        int cantidad;
        double precioBase = 0, precioFinal = 0;

        System.out.println("\nVenta de entradas");

        do {
            System.out.print("Seleccione ubicacion (VIP / Platea / General): ");
            ubicacion = sc.nextLine();
        } while (!(ubicacion.equalsIgnoreCase("VIP") || ubicacion.equalsIgnoreCase("Platea") || ubicacion.equalsIgnoreCase("General")));

        if (ubicacion.equalsIgnoreCase("VIP")) precioBase = precioVIP;
        else if (ubicacion.equalsIgnoreCase("Platea")) precioBase = precioPlatea;
        else precioBase = precioGeneral;

        cantidad = leerEnteroValido("Ingrese la cantidad de entradas que desea: ", 1, capacidad);

        do {
            System.out.print("Tipo de cliente (Normal / Estudiante / Tercera Edad): ");
            tipoCliente = sc.nextLine();
        } while (!(tipoCliente.equalsIgnoreCase("Normal") || tipoCliente.equalsIgnoreCase("Estudiante") || tipoCliente.equalsIgnoreCase("Tercera Edad")));

        boolean aplico3x2 = false;

        if (cantidad >= 3) {
            int grupos = cantidad / 3;
            int resto = cantidad % 3;
            precioFinal = (grupos * 2 * precioBase) + (resto * precioBase);
            aplico3x2 = true;
        } else {
            precioFinal = cantidad * precioBase;
        }

        String descuentoAplicado = "";

        if (tipoCliente.equalsIgnoreCase("Estudiante")) {
            precioFinal = precioFinal * 0.90;
            descuentoAplicado += "Descuento de estudiante aplicado";
        } else if (tipoCliente.equalsIgnoreCase("Tercera Edad")) {
            precioFinal = precioFinal * 0.85;
            descuentoAplicado += "Descuento de tercera edad aplicado";
        }

        if (aplico3x2) {
            if (!descuentoAplicado.isEmpty()) descuentoAplicado += ", ";
            descuentoAplicado += "Promocion 3x2 aplicada";
        }

        String mensajeConfirmacion = "Desea confirmar la compra de " + cantidad + " entradas por $" + precioFinal;
        if (!descuentoAplicado.isEmpty()) mensajeConfirmacion += " (" + descuentoAplicado + ")";
        mensajeConfirmacion += "? (si/no): ";

        if (leerConfirmacion(mensajeConfirmacion)) {
            StringBuilder numerosEntradas = new StringBuilder();
            double precioUnitarioConDescuento = precioFinal / cantidad;
            for (int i = 0; i < cantidad; i++) {
                Entrada entrada = new Entrada(contadorEntradas++, ubicacion, tipoCliente, precioUnitarioConDescuento);
                entradasVendidas.add(entrada);
                numerosEntradas.append("#").append(entrada.numero).append(" ");
            }
            totalEntradasVendidas += cantidad;
            ingresosTotales += precioFinal;
            System.out.println("Compra realizada con exito!");
            System.out.println("Numeros de entradas compradas: " + numerosEntradas);
        } else {
            System.out.println("Compra cancelada.");
        }
    }

    public void mostrarPromociones() {
        System.out.println("\nPromociones disponibles");
        System.out.println("· 10% de descuento para estudiantes.");
        System.out.println("· 15% de descuento para personas de la tercera edad.");
        System.out.println("· Compra 3 entradas y paga solo 2.");
    }

    public void buscarEntrada() {
        System.out.println("\nBusqueda de entradas");
        int numero = leerEnteroValido("Ingrese el numero de entrada a buscar: ", 1, Integer.MAX_VALUE);

        boolean encontrada = false;
        for (Entrada e : entradasVendidas) {
            if (e.numero == numero) {
                System.out.println("Entrada encontrada:");
                System.out.println(e);
                encontrada = true;
                break;
            }
        }
        if (!encontrada) System.out.println("No se encontro la entrada.");
    }

    public void eliminarEntrada() {
        System.out.println("\nEliminacion de entrada");
        int numero = leerEnteroValido("Ingrese el numero de entrada a eliminar: ", 1, Integer.MAX_VALUE);

        for (Entrada e : entradasVendidas) {
            if (e.numero == numero) {
                if (leerConfirmacion("Desea eliminar la entrada #" + numero + "? (si/no): ")) {
                    entradasVendidas.remove(e);
                    System.out.println("Entrada #" + numero + " eliminada.");
                } else {
                    System.out.println("Eliminacion cancelada.");
                }
                return;
            }
        }
        System.out.println("Entrada no encontrada.");
    }

    public void mostrarEstadisticas() {
        System.out.println("\nEstadisticas");
        System.out.println("Total de entradas vendidas: " + totalEntradasVendidas);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }

    private int leerEnteroValido(String mensaje, int min, int max) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(sc.nextLine());
                if (valor >= min && valor <= max) return valor;
                System.out.println("Error: ingrese un numero entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un numero valido.");
            }
        }
    }

    private boolean leerConfirmacion(String mensaje) {
        String respuesta;
        while (true) {
            System.out.print(mensaje);
            respuesta = sc.nextLine().trim().toLowerCase();
            if (respuesta.equals("si")) return true;
            if (respuesta.equals("no")) return false;
            System.out.println("Respuesta invalida. Escriba 'si' o 'no'.");
        }
    }

    public static void main(String[] args) {
        TeatroMoro3 app = new TeatroMoro3();
        app.menu();
    }
}

