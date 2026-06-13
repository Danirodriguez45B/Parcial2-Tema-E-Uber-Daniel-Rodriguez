package uber;

import java.util.Objects;

public class Usuario {
    private String user;
    private int pass;

    // Constructor sin parametros
    public Usuario() {
    }

    // Constructor con parametros
    public Usuario(String user, int pass) {
        this.user = user;
        this.pass = pass;
    }

    public boolean validarPassword(int contra) {
        return this.pass == contra;
    }

    public void cambioPassword(String newPass) {
        this.pass = Integer.parseInt(newPass);
    }

    public void delay(int mili) throws InterruptedException {
        try {
            Thread.sleep(mili);
        } catch (InterruptedException e) {
            System.out.println("Delay de {" + mili + "} milisegundos");
            throw e; // aca lanza la excepcion requerida por la prueba de timeout
        }
    }

    public boolean usuariosDiferentes(Usuario u2) {
        if (u2 == null) return true;
        return !Objects.equals(this.user, u2.user) || this.pass != u2.pass;
    }

    // Getters y Setters para las pruebas
    public String getUser() { return user; }
    public int getPass() { return pass; }
}
