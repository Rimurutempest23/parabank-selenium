package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MENSAJE_RESULTADO;

public class ElMensajeDePago {
    public static Question<String> actual() { return Question.about("el detalle del pago").answeredBy(actor -> MENSAJE_RESULTADO.resolveFor(actor).getText().trim()); }
    private ElMensajeDePago() { }
}
