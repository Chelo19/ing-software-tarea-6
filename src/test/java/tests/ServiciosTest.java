package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiciosTest {
    @Test
    void registrarLlamadaAcumulaMinutos() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeMarcelo = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);

        // Definir las llamadas
        int primeraLlamada = 30;
        int segundaLlamada = 20;

        // Registrar la primera llamada
        telefonoDeMarcelo.registrarLlamada(primeraLlamada);

        // Registrar la segunda llamada y obtener el resultado
        int resultado = telefonoDeMarcelo.registrarLlamada(segundaLlamada);

        // Imprimir los resultados
        System.out.println("\nPrueba: acumular minutos");
        System.out.println("Primera llamada: " + primeraLlamada + " minutos");
        System.out.println("Segunda llamada: " + segundaLlamada + " minutos");
        System.out.println("Total esperado: 50 minutos");
        System.out.println("Total obtenido: " + resultado + " minutos");

        // Validar el resultado
        assertEquals(50, resultado);
    }

    // Validar si esto tenemos que incluirlo
    @Test
    void registrarLlamadaRechazaMinutosNegativos() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeLaura = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);

        // Definir los minutos
        int minutos = -5;

        // Imprimir los resultados
        System.out.println("\nPrueba: rechazar minutos negativos");
        System.out.println("Minutos ingresados: " + minutos);
        System.out.println("Resultado esperado: IllegalArgumentException");

        // Validar el resultado
        assertThrows(
                IllegalArgumentException.class, () -> telefonoDeLaura.registrarLlamada(minutos),
                "Los minutos deben ser positivos");
    }

    @Test
    void calcularFacturaSinMinutosExtra() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeGuillermo = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);

        // Definir los minutos y el descuento
        int minutos = 50;
        float descuento = 0;

        // Registrar los minutos y calcular la factura
        telefonoDeGuillermo.registrarLlamada(minutos);
        float resultado = telefonoDeGuillermo.calcularFactura(descuento);

        // Imprimir los resultados
        System.out.println("\nPrueba: factura sin minutos extra");
        System.out.println("Costo base: $200; minutos incluidos: 100; tarifa extra: $2");
        System.out.println("Minutos consumidos: " + minutos);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Factura esperada: $200.0");
        System.out.println("Factura obtenida: $" + resultado);

        // Validar el resultado
        assertEquals(200f, resultado, 0.01f);
    }

    @Test
    void calcularFacturaConMinutosExtraYDescuento() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeGignac = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);

        // Definir los minutos y el descuento
        int minutos = 130;
        float descuento = 10;

        // Registrar los minutos y calcular la factura
        telefonoDeGignac.registrarLlamada(minutos);
        float resultado = telefonoDeGignac.calcularFactura(descuento);

        // Imprimir los resultados
        System.out.println("\nPrueba: factura con minutos extra y descuento");
        System.out.println("Costo base: $200; minutos incluidos: 100; tarifa extra: $2");
        System.out.println("Minutos consumidos: " + minutos);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Factura esperada: $234.0");
        System.out.println("Factura obtenida: $" + resultado);

        // Validar el resultado
        assertEquals(234f, resultado, 0.01f);
    }

    @Test
    void calcularFacturaRechazaDescuentoInvalido() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeMessi = new Telefonia(1, "Ana", "Calle Uno", 200, 100, 2);

        // Definir el descuento
        float descuento = 110;

        // Imprimir los resultados
        System.out.println("\nPrueba: rechazar descuento inválido");
        System.out.println("Descuento ingresado: " + descuento + "%");
        System.out.println("Resultado esperado: IllegalArgumentException");

        // Validar el resultado
        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class, () -> telefonoDeMessi.calcularFactura(descuento));

        System.out.println("Resultado obtenido: " + excepcion.getClass().getSimpleName());
        System.out.println("Mensaje: " + excepcion.getMessage());
    }

    @Test
    void estimarTiempoDescargaCalculaSegundos() {
        // ServicioInternet(numCuenta = 2, nomCliente = "Luis", domicilio = "Calle Dos", costo = 400, velocidad = 100)
        ServicioInternet internetDeCarlos = new ServicioInternet(2, "Luis", "Calle Dos", 400, 100);

        // Definir el tamaño del archivo
        double tamanoGB = 1;

        // Estimar el tiempo de descarga
        double resultado = internetDeCarlos.estimarTiempoDescarga(tamanoGB);

        // Imprimir los resultados
        System.out.println("\nPrueba: estimar tiempo de descarga");
        System.out.println("Velocidad del plan: 100 Mbps");
        System.out.println("Tamaño del archivo: " + tamanoGB + " GB");
        System.out.println("Tiempo esperado: 80.0 segundos");
        System.out.println("Tiempo obtenido: " + resultado + " segundos");

        // Validar el resultado
        assertEquals(80.0, resultado, 0.01);
    }

    @Test
    void estimarTiempoDescargaRechazaTamanoNegativo() {
        // ServicioInternet(numCuenta = 2, nomCliente = "Luis", domicilio = "Calle Dos", costo = 400, velocidad = 100)
        ServicioInternet internetDeRodrigo = new ServicioInternet(2, "Luis", "Calle Dos", 400, 100);

        // Definir el tamaño del archivo
        double tamanoGB = -1;

        // Imprimir los resultados
        System.out.println("\nPrueba: rechazar tamaño negativo");
        System.out.println("Tamaño ingresado: " + tamanoGB + " GB");
        System.out.println("Resultado esperado: IllegalArgumentException");

        // Validar el resultado
        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class, () -> internetDeRodrigo.estimarTiempoDescarga(tamanoGB));
                
        System.out.println("Resultado obtenido: " + excepcion.getClass().getSimpleName());
        System.out.println("Mensaje: " + excepcion.getMessage());
    }

    @Test
    void cambiarPlanActualizaCostoYVelocidad() {
        // ServicioInternet(numCuenta = 2, nomCliente = "Luis", domicilio = "Calle Dos", costo = 400, velocidad = 100)
        ServicioInternet internetDeHumbertoSuazo = new ServicioInternet(2, "Luis", "Calle Dos", 400, 100);

        // Definir la nueva velocidad y el nuevo costo
        int nuevaVelocidad = 200;
        float nuevoCosto = 600;

        // Cambiar el plan y obtener el resultado
        float resultado = internetDeHumbertoSuazo.cambiarPlan(nuevaVelocidad, nuevoCosto);

        // Obtener el costo guardado y el tiempo de descarga
        float costoGuardado = internetDeHumbertoSuazo.getCosto();
        double tiempo = internetDeHumbertoSuazo.estimarTiempoDescarga(1);

        // Imprimir los resultados
        System.out.println("\nPrueba: cambiar plan de Internet");
        System.out.println("Nueva velocidad: " + nuevaVelocidad + " Mbps");
        System.out.println("Nuevo costo: $" + nuevoCosto);
        System.out.println("Costo esperado: $600.0; obtenido: $" + resultado);
        System.out.println("Costo guardado esperado: $600.0; obtenido: $" + costoGuardado);
        System.out.println("Descarga de 1 GB: esperado 40.0 segundos; obtenido " + tiempo);

        // Validar el resultado
        assertEquals(600f, resultado, 0.01f);
        assertEquals(600f, costoGuardado, 0.01f);
        assertEquals(40.0, tiempo, 0.01);
    }

    @Test
    void cambiarPlanRechazaVelocidadInvalida() {
        // ServicioInternet(numCuenta = 2, nomCliente = "Luis", domicilio = "Calle Dos", costo = 400, velocidad = 100)
        ServicioInternet internetDeBrunetta = new ServicioInternet(2, "Luis", "Calle Dos", 400, 100);

        // Definir la nueva velocidad y el nuevo costo
        int nuevaVelocidad = 0;
        float nuevoCosto = 600;

        // Imprimir los resultados
        System.out.println("\nPrueba: rechazar velocidad inválida");
        System.out.println("Velocidad ingresada: " + nuevaVelocidad + " Mbps");
        System.out.println("Costo ingresado: $" + nuevoCosto);
        System.out.println("Resultado esperado: IllegalArgumentException");

        // Validar el resultado
        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class, () -> internetDeBrunetta.cambiarPlan(nuevaVelocidad, nuevoCosto));
        System.out.println("Resultado obtenido: " + excepcion.getClass().getSimpleName());
        System.out.println("Mensaje: " + excepcion.getMessage());

        // Obtener el costo guardado y el tiempo de descarga
        float costoGuardado = internetDeBrunetta.getCosto();
        double tiempo = internetDeBrunetta.estimarTiempoDescarga(1);
        System.out.println("Costo conservado: esperado $400.0; obtenido $" + costoGuardado);
        System.out.println("Descarga de 1 GB: esperado 80.0 segundos; obtenido " + tiempo);

        // Validar el resultado
        assertEquals(400f, costoGuardado, 0.01f);
        assertEquals(80.0, tiempo, 0.01);
    }

    @Test
    void subclaseHeredaDatosDelCliente() {
        // Telefonia(numCuenta = 1, nomCliente = "Ana", domicilio = "Calle Uno", costo = 200, minutosIncluidos = 100, tarifaMinutoExtra = 2)
        Telefonia telefonoDeAlanPulido = new Telefonia(1, "Alan Pulido", "Calle Uno", 200, 100, 2);

        // Imprimir los resultados
        System.out.println("\nPrueba: consultar datos heredados");
        System.out.println("Cuenta: esperado 1; obtenido " + telefonoDeAlanPulido.getNumCuenta());
        System.out.println("Cliente: esperado Alan Pulido; obtenido " + telefonoDeAlanPulido.getNomCliente());
        System.out.println("Domicilio: esperado Calle Uno; obtenido " + telefonoDeAlanPulido.getDomicilio());
        System.out.println("Costo: esperado $200.0; obtenido $" + telefonoDeAlanPulido.getCosto());

        // Validar el resultado
        assertEquals(1, telefonoDeAlanPulido.getNumCuenta());
        assertEquals("Alan Pulido", telefonoDeAlanPulido.getNomCliente());
        assertEquals("Calle Uno", telefonoDeAlanPulido.getDomicilio());
        assertEquals(200f, telefonoDeAlanPulido.getCosto(), 0.01f);
    }
}
