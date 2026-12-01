package tests;

public class ServiciosTI {
    private int num_cuenta;
    private String nom_cliente;
    private String domicilio;
    protected float costo;

    public ServiciosTI(int numCuenta, String nomCliente, String domicilio, float costo) {
        this.num_cuenta = numCuenta;
        this.nom_cliente = nomCliente;
        this.domicilio = domicilio;
        this.costo = costo;
    }

    public int getNumCuenta() { return num_cuenta; }
    public String getNomCliente() { return nom_cliente; }
    public String getDomicilio() { return domicilio; }
    public float getCosto() { return costo; }
}
