# Tarea 6: servicios de TI

Ejemplo sencillo de herencia en **Java**, con pruebas unitarias en **JUnit 5**.

## Cómo ejecutar las pruebas

1. Instalar JDK 17 o superior, Maven y Visual Studio Code.
2. Abrir esta carpeta en VS Code.
3. Instalar la extensión **Extension Pack for Java** de Microsoft, que incluye
   el ejecutor de pruebas Java.
4. Abrir la terminal integrada y ejecutar:

```sh
mvn -Dmaven.repo.local=.m2-repository test
```

JUnit 5.11.4 está declarado en `pom.xml`. Maven descarga las dependencias
la primera vez; no es necesario instalar JUnit manualmente.
También se pueden ejecutar las pruebas desde el panel **Testing** de VS Code.

## Clases

- `ServiciosTI`: clase padre con `num_cuenta` (int), `nom_cliente` (String),
  `domicilio` (String) y `costo` (float).
- `Telefonia`: hereda de `ServiciosTI`. Agrega `minutosIncluidos` (int),
  `tarifaMinutoExtra` (float) y `minutosConsumidos` (int).
- `ServicioInternet`: hereda de `ServiciosTI`. Agrega `velocidadMbps` (int).
  Representa el servicio de acceso a Internet de una compañía de TI.

## Métodos de las subclases

1. **Telefonia.registrarLlamada(int minutos)**
   Recibe minutos positivos, los suma al consumo y devuelve el total (int).
   Rechaza cero o negativos con `IllegalArgumentException`.
2. **Telefonia.calcularFactura(float descuento)**
   Recibe un descuento entre 0 y 100 y devuelve el importe (float).
   Suma al costo mensual los minutos que exceden los incluidos, y aplica
   el descuento. Rechaza descuentos inválidos con `IllegalArgumentException`.
3. **ServicioInternet.estimarTiempoDescarga(double tamanoGB)**
   Recibe el tamaño del archivo en GB y devuelve los segundos (double).
   Fórmula: `tamanoGB * 8000 / velocidadMbps`.
   Rechaza tamaños negativos o no finitos con `IllegalArgumentException`.
4. **ServicioInternet.cambiarPlan(int nuevaVelocidad, float nuevoCosto)**
   Recibe una velocidad positiva y un costo no negativo, actualiza ambos
   y devuelve el costo (float). Rechaza datos inválidos con
   `IllegalArgumentException`, sin modificar el plan.

Los getters de la clase padre permiten consultar los datos; no se cuentan
como los dos métodos de negocio de cada subclase.

## Casos de prueba

Para telefonía se usa costo de $200, 100 minutos incluidos y $2 por minuto extra.
Para Internet se usa costo de $400 y velocidad de 100 Mbps.

1. Registrar llamadas de 30 y 20 minutos: total esperado **50**.
2. Registrar una llamada de -5 minutos: **IllegalArgumentException**.
3. Facturar 50 minutos, sin descuento: **$200**.
4. Facturar 130 minutos con 10% de descuento: **$234**.
5. Aplicar un descuento de 110%: **IllegalArgumentException**.
6. Descargar 1 GB a 100 Mbps: **80 segundos**.
7. Descargar un archivo de -1 GB: **IllegalArgumentException**.
8. Cambiar a 200 Mbps y $600: costo **$600**, descarga de 1 GB en **40 segundos**.
9. Cambiar a 0 Mbps: **IllegalArgumentException**; conserva $400 y 100 Mbps.
10. Consultar datos heredados: cuenta **1**, cliente **Ana**, domicilio
    **Calle Uno**, costo **$200**.

Resultado de la ejecución: **10 pruebas, 0 fallas, 0 errores y 0 omitidas**.
Una prueba de entrada inválida aprueba si se lanza la excepción esperada.
Los resultados individuales están en `reportes/resultados.txt` y la salida
completa de Maven en `reportes/ejecucion-maven.txt`.

Para las capturas de entrega, ejecutar el comando anterior y capturar el
resultado de la terminal o del panel Testing. Todavía no se han tomado capturas.

## Demostración opcional

Después de compilar con el comando de pruebas:

```sh
java --class-path target/classes tarea6.java
```

Es un ejemplo académico: los datos iniciales de los clientes y las tarifas
se proporcionan correctamente al construir los objetos. Se utilizan precios
sin impuestos y tiempos de descarga teóricos. Las comparaciones de decimales
en las pruebas usan una tolerancia de 0.01.
