package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class ElErrorDeRegistro {
    public static Question<String> queContiene(String esperado) {
        return Question.about("el error de validación").answeredBy(actor -> {
            if (esperado.startsWith("First name")) return ERROR_NOMBRE.resolveFor(actor).getText().trim();
            if (esperado.startsWith("Social Security")) return ERROR_SSN.resolveFor(actor).getText().trim();
            return ERROR_CONFIRMACION.resolveFor(actor).getText().trim();
        });
    }
    private ElErrorDeRegistro() { }
}
