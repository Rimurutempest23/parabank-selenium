package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ERROR_CUENTA;

public class ElErrorDePago {
    public static Question<String> actual() {
        return Question.about("el error de validación de Bill Pay")
                .answeredBy(actor -> ERROR_CUENTA.resolveFor(actor).getText().trim());
    }
    private ElErrorDePago() { }
}
