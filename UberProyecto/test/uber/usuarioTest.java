package uber;

import java.time.LocalDate;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class usuarioTest {
    
    
    private static Usuario usr;
    private static int numeroTest = 0;

    @BeforeClass
    public static void antesDeTodo() {
        usr = new Usuario("Juanjo", 1212);
        System.out.println("TEST de usuario");
    }

    @AfterClass
    public static void despuesDeTodo() {
        // aca muestro la fecha de ayer
        LocalDate ayer = LocalDate.now().minusDays(1);
        System.out.println(ayer + " Fin de las pruebas ");
    }

    @Before
    public void beforeEach() {
        numeroTest++;
        System.out.println("Iniciando Test i: " + numeroTest);
    }

    @After
    public void afterEach() {
        System.out.println("Finalizado Test i: " + numeroTest);
    }

    @Test
    public void testValidarUsr() {
        // tiene que FALLAR porque 2222 != 1212
        boolean resultado = usr.validarPassword(2222);
        assertTrue(resultado); 
    }

    @Test
    public void testValidarEmail() {
       
        String email = "jorges@tototita.com";
        boolean tieneFormato = email.contains("@") && email.contains(".") && email.length() < 20;
        assertTrue(tieneFormato); // aca tiene que tener ÉXITO
    }

    @Test
    public void testCambioPass() {
        usr.cambioPassword("1234");
        assertEquals(1234, usr.getPass()); // aca tiene que tener ÉXITO
    }

    @Test(timeout = 30)
    public void testDelay() throws InterruptedException {
        //  aca Llamo a delay con 50ms estando el timeout en 30ms. Debe causar ERROR
        usr.delay(50);
    }

    @Test
    public void testUsuariosDiferentes() {
        Usuario u1 = new Usuario("Pedro", 9999);
        Usuario u2 = new Usuario("Marta", 8888);
        
        // Verifico si los objetos son logicamente diferentes en sus valores
        assertTrue(u1.usuariosDiferentes(u2));
        assertNotSame("mismo usuario", u1, u2); // aca tiene que tener ÉXITO
    }
}
