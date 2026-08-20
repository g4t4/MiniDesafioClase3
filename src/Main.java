public class Main {
    public static void main(String[] args) {

        Reserva reserva1 = new Reserva("Laptop Lenovo IdeaPad", 450000, 10);
        Reserva reserva2 = new Reserva("Mouse Logitech M170", 8000, 25);

        System.out.println("===== RESERVA 1 =====");
        reserva1.mostrarInformacion();
        reserva1.reservar(3);

        double total1 = reserva1.calcularTotal(3);
        System.out.println("Total sin descuento (3 unidades): $" + total1);

        double total1Desc = reserva1.calcularTotal(3, 10);
        System.out.println("Total con 10% de descuento: $" + total1Desc);

        System.out.println();
        System.out.println("===== RESERVA 2 =====");
        reserva2.mostrarInformacion();

        reserva2.reservar(30);
        reserva2.reservar(0);
        reserva2.reservar(-2);
        reserva2.reservar(5);

        double total2 = reserva2.calcularTotal(5, 15);
        System.out.println("Total con 15% de descuento: $" + total2);
    }
}
