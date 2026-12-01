package tests;

public class ServicioInternet extends ServiciosTI {
    private int velocidadMbps;

    public ServicioInternet(int numCuenta, String nomCliente, String domicilio, float costo, int velocidadMbps) {

        // Llamada al constructor de la clase padre
        super(numCuenta, nomCliente, domicilio, costo);

        // Excepción si la velocidad es negativa
        if (velocidadMbps <= 0) {
            throw new IllegalArgumentException("La velocidad debe ser positiva");
        }

        // Inicialización del atributo
        this.velocidadMbps = velocidadMbps;
    }

    // Recibe el tamaño en GB y devuelve el tiempo estimado en segundos.
    public double estimarTiempoDescarga(double tamanoGB) {

        // Excepción si el tamaño es negativo o infinito
        if (!Double.isFinite(tamanoGB) || tamanoGB < 0) {
            throw new IllegalArgumentException("El tamaño no puede ser negativo ni infinito");
        }

        // Calcula el tiempo de descarga y lo regresa
        return tamanoGB * 8000 / velocidadMbps;
    }

    // Recibe una velocidad y un costo; actualiza el plan y devuelve su costo.
    public float cambiarPlan(int nuevaVelocidad, float nuevoCosto) {

        // Excepción si la velocidad es negativa o infinito, o el costo es negativo o infinito
        if (nuevaVelocidad <= 0 || !Float.isFinite(nuevoCosto) || nuevoCosto < 0) {
            throw new IllegalArgumentException("La velocidad o el costo no son válidos");
        }

        // Actualización de los atributos
        velocidadMbps = nuevaVelocidad;
        costo = nuevoCosto;

        // Regresa el costo actualizado
        return costo;
    }
}
