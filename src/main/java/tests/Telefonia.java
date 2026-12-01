package tests;

public class Telefonia extends ServiciosTI {
    private int minutosIncluidos;
    private float tarifaMinutoExtra;
    private int minutosConsumidos;

    public Telefonia(int numCuenta, String nomCliente, String domicilio, float costo,
                     int minutosIncluidos, float tarifaMinutoExtra) {

        // Llamada al constructor de la clase padre
        super(numCuenta, nomCliente, domicilio, costo);

        // Inicialización de los atributos
        this.minutosIncluidos = minutosIncluidos;
        this.tarifaMinutoExtra = tarifaMinutoExtra;
        this.minutosConsumidos = 0;
    }

    // Recibe una cantidad de minutos a consumir, los acumula y devuelve el total de minutos consumidos.
    public int registrarLlamada(int minutos) {

        // Excepción si los minutos son negativos
        if (minutos <= 0) {
            throw new IllegalArgumentException("Los minutos deben ser positivos");
        }

        // Acumula los minutos consumidos
        minutosConsumidos += minutos;

        // Regresa el total de minutos consumidos
        return minutosConsumidos;
    }

    // Recibe un descuento de 0 a 100 y devuelve el importe de la factura.
    public float calcularFactura(float descuento) {

        // Excepción si el descuento es negativo o infinito, o está fuera del rango de 0 a 100
        if (!Float.isFinite(descuento) || descuento < 0 || descuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        // Calcula los minutos extra
        int minutosExtra = Math.max(0, minutosConsumidos - minutosIncluidos);

        // Calcula el subtotal
        float subtotal = costo + minutosExtra * tarifaMinutoExtra;

        // Calcula el total con el descuento y lo regresa
        return subtotal * (1 - descuento / 100);
    }
}
