package uber;

import java.time.LocalDateTime;

public class Calificacion {
    private int stars;
    private String motivo;
    private LocalDateTime fecha;

    public Calificacion(int e, String m) { 
        this.stars = e; 
        this.motivo = m; 
        this.fecha = LocalDateTime.now(); 
    }
}
