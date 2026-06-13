package uber;

public class Conductor extends UsrCuenta {
    private String nroLicencia;
    private boolean estadoDisp;
    
    // aca tengo las Relaciones materializadas en atributos directos
    private Wallet wallet;
    private Vehiculo vehiculo;

    public Conductor(String nombre, String email, String telefono, int password, String nroLicencia, Vehiculo vehiculo) {
        super(nombre, email, telefono, password);
        this.nroLicencia = nroLicencia;
        this.estadoDisp = true;
        this.wallet = new Wallet("W-" + telefono, 0.0);
        this.vehiculo = vehiculo;
    }

    public void aceptarViaje(Viaje v) {
        this.estadoDisp = false;
        v.asignarConductor(this);
    }

    public void finalizarViaje(Viaje v) {
        this.estadoDisp = true;
        System.out.println("Viaje " + v + " concluido.");
    }

    public void calificarViaje(Viaje v, int estrellas) {
        System.out.println("Pasajero calificado con " + estrellas + " estrellas.");
    }
}
