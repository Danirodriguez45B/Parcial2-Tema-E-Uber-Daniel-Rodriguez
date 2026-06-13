package uber;

public class UsrCuenta {
    protected String codCuenta;
    protected String nombre;
    protected String email;
    protected String telefono;
    protected int password;
    protected double promedioCalif;

    public UsrCuenta() {}

    public UsrCuenta(String nombre, String email, String telefono, int password) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
        this.promedioCalif = 5.0; // aca Inicia con 5 estrellas
    }

    public boolean validarPassword(int contra) {
        return this.password == contra;
    }

    public void cambioPassword(String newPass) {
        this.password = Integer.parseInt(newPass);
    }

    public boolean usuariosDiferentes(UsrCuenta u2) {
        if (u2 == null) return true;
        return !this.codCuenta.equals(u2.codCuenta);
    }

    public void actualizarPromedio() {
        
    }
}