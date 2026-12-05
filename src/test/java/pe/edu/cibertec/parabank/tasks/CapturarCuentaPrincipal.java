package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class CapturarCuentaPrincipal {
    public static Performable datosDelResumen() {
        return Task.where("{0} guarda su cuenta principal y saldo",
                Click.on(ENLACE_RESUMEN),
                WaitUntil.the(pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_PRINCIPAL, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                AccionScreenplay.ejecutar(actor -> {
                    String cuenta = Text.of(pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_PRINCIPAL).answeredBy(actor).trim();
                    String saldo = Text.of(SALDO_PRINCIPAL).answeredBy(actor).replace("$", "").trim();
                    actor.remember(pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL, cuenta);
                    actor.remember(ClavesMemoria.SALDO_INICIAL, saldo);
                }),
                Click.on(CUENTA_PRINCIPAL)
        );
    }
    private CapturarCuentaPrincipal() { }
}
