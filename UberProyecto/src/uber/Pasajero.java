package uber;

import java.util.ArrayList;
import java.util.List;

public class Pasajero extends UsrCuenta {
    // aca la Relación materializada con atributo
    private List<TarjetaCredito> listaTarjetas;

    public Pasajero(String nombre, String email, String telefono, int password) {
        super(nombre, email, telefono, password);
        this.listaTarjetas = new ArrayList<>();
    }

    public void solicitarViaje(Punto puntoA, Punto puntoB) {
        System.out.println("Solicitando viaje desde " + puntoA + " hasta " + puntoB);
    }

    public void calificarViaje(Viaje v, int estrellas) {
        System.out.println("Viaje calificado con: " + estrellas + " estrellas");
    }

    public void agregarTarjeta(TarjetaCredito tarjeta) {
        this.listaTarjetas.add(tarjeta);
    }
}
