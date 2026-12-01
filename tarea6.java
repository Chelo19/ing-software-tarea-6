import tests.ServicioInternet;
import tests.Telefonia;

class tarea6 {
    public static void main(String[] args) {
        Telefonia telefono = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);
        telefono.registrarLlamada(130);
        System.out.printf("Factura con descuento: $%.2f%n", telefono.calcularFactura(10));

        ServicioInternet internet = new ServicioInternet(2, "Luis", "Calle Dos", 400, 100);
        System.out.println("Descarga de 1 GB: " + internet.estimarTiempoDescarga(1) + " segundos");
        internet.cambiarPlan(200, 600);
        System.out.println("Con el nuevo plan: " + internet.estimarTiempoDescarga(1) + " segundos");
    }
}
