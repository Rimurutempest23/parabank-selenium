package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import net.serenitybdd.screenplay.waits.WaitUntil;
import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.*;

public class TransferirFondos {
    public static Performable monto(String monto) {
        return Task.where("{0} transfiere " + monto + " dólares a la cuenta nueva",
                Click.on(ENLACE_TRANSFERIR),
                WaitUntil.the(DESTINO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                AccionScreenplay.ejecutar(actor -> {
                    SelectFromOptions.byValue((String) actor.recall(pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL)).from(ORIGEN).performAs(actor);
                    SelectFromOptions.byValue((String) actor.recall(NUEVA_CUENTA)).from(DESTINO).performAs(actor);
                }),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(MENSAJE_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
    private TransferirFondos() { }
}
