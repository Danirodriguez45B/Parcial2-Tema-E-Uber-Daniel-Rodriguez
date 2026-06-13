package uber;

public class TarjetaCredito {
    private String nroTarjeta;
    private String fechaVenc;
    private boolean titular;

    public TarjetaCredito(String nro, String venc, boolean tit) {
        this.nroTarjeta = nro; 
        this.fechaVenc = venc; 
        this.titular = tit;
    }
}