public class Reserva {

    private String producto;
    private double precio;
    private int cantidadDisponible;

    public Reserva(String producto, double precio, int cantidadDisponible) {
        this.producto = producto;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    public void mostrarInformacion() {
        System.out.println("Producto: " + producto);
        System.out.println("Precio unitario: $" + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
    }

    public void reservar(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor a 0.");
            return;
        }
        if (cantidad > cantidadDisponible) {
            System.out.println("Error: no hay stock suficiente. Disponible: " + cantidadDisponible);
            return;
        }

        cantidadDisponible -= cantidad;
        System.out.println("Reserva realizada con éxito: " + cantidad + " unidad(es) de " + producto);

        System.out.println("Stock restante: " + cantidadDisponible);
    }

    public double calcularTotal(int cantidad) {
        return precio * cantidad;
    }

    public double calcularTotal(int cantidad, double porcentajeDescuento) {
        double totalSinDescuento = calcularTotal(cantidad);
        double descuento = totalSinDescuento * (porcentajeDescuento / 100);
        return totalSinDescuento - descuento;
    }
    public String getProducto() {
        return producto;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }
}
