package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE;

public class ElMensajeDeRegistro {
    public static Question<String> actual() { return Question.about("el mensaje del registro").answeredBy(actor -> MENSAJE.resolveFor(actor).getText().trim()); }
    private ElMensajeDeRegistro() { }
}
