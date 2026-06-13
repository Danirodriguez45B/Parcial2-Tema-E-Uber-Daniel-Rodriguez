package uber;

import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class parameterMailTest {

    private String emailInput;
    private boolean resultadoEsperado;

    public parameterMailTest(String emailInput, boolean resultadoEsperado) {
        this.emailInput = emailInput;
        this.resultadoEsperado = resultadoEsperado;
    }

    @Parameters
    public static Collection<Object[]> data() {
        
        return Arrays.asList(new Object[][] {
            {"jorges@tototita.com", true},
            {"jorges@tototitacom", false},
            {"jorgesystototita.com", false},
            {"@jorgesystototita.com", false},
            {".jorgesystototita@com", false}
        });
    }

    
    public static boolean ValidarMail(String email) {
        Pattern pattern = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher matcher = pattern.matcher(email);
        return matcher.find();
    }

    @Test
    public void testValidarEmailParametrizado() {
        assertEquals(resultadoEsperado, ValidarMail(emailInput));
    }
}