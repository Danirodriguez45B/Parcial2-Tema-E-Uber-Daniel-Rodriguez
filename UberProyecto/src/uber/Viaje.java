package uber;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Viaje {
    private Punto origen;
    private Punto destino;
    private double monto;
    private String estado; // pendiente, confirmado, cancelado, concluido
    private LocalDateTime fechaCreacion;
    
    // Relaciones materializadas
    private Conductor conductorAsignado;
    private Pasajero pasajero;
    private List<Calificacion> calificaciones;

    public Viaje(Punto origen, Punto destino, Pasajero pasajero) {
        this.origen = origen;
        this.destino = destino;
        this.pasajero = pasajero;
        this.estado = "pendiente";
        this.fechaCreacion = LocalDateTime.now();
        this.calificaciones = new ArrayList<>();
    }

    public void calcularDistanciaTiempoPrecio() {
        // Simulacion de la formula General:
        // Precio = Tarifa Base + (Tarifa por Distancia * Distancia) + (Tarifa por Tiempo * Tiempo) + Cargo por Demanda
        double tarifaBase = 500.0;
        this.monto = tarifaBase + 1500.0; // Valor de ejemplo calculado
    }

    public void asignarConductor(Conductor c) {
        this.conductorAsignado = c;
        this.estado = "confirmado";
    }

    public boolean cancelar(int minutosPrevio) {
        if (minutosPrevio >= 60) {
            this.estado = "cancelado";
            return true;
        }
        return false;
    }
}
