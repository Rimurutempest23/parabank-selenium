package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.DETALLE_TRANSFERENCIA;

public class ElDetalleDeTransferencia {
    public static Question<String> actual() { return Question.about("el detalle de la transferencia").answeredBy(actor -> DETALLE_TRANSFERENCIA.resolveFor(actor).getText().trim()); }
    private ElDetalleDeTransferencia() { }
}
