package uber;

import java.util.Arrays;
import java.util.Collection;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class parameterUserTest {

    private String inputPass;
    private Usuario usuarioInstancia;
    private int valorEsperado;

    // aca pongo el constructor que recibe la fila de datos para la prueba
    public parameterUserTest(String inputPass, Usuario usuarioInstancia, int valorEsperado) {
        this.inputPass = inputPass;
        this.usuarioInstancia = usuarioInstancia;
        this.valorEsperado = valorEsperado;
    }

    @Parameters
    public static Collection<Object[]> data() {
        Usuario baseUsr = new Usuario("TestUser", 1212);
        // Matriz de prueba
        return Arrays.asList(new Object[][] {
            {"1234", baseUsr, 1234}, // Exito: cambia a 1234 y espera 1234
            {"123", baseUsr, 1234},  // Fallo: cambia a 123 y espera 1234
            {"1234", baseUsr, 1234}  // Exito: cambia a 1234 y espera 1234
        });
    }

    @Test
    public void testTestCambioPass() {
        usuarioInstancia.cambioPassword(inputPass);
        assertEquals(valorEsperado, usuarioInstancia.getPass());
    }
}