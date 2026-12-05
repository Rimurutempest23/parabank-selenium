package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import pe.edu.cibertec.parabank.models.Beneficiario;
import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.ENLACE_RESUMEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL;

public class PagarServicio {
    public static Performable alBeneficiario(Beneficiario pago) {
        return Task.where("{0} paga " + pago.nombre() + " desde su cuenta principal",
                Click.on(ENLACE_RESUMEN),
                WaitUntil.the(ENLACE_RESUMEN, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Click.on(ENLACE_PAGAR),
                WaitUntil.the(BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(pago.nombre()).into(BENEFICIARIO),
                Enter.theValue("123 Test Street").into(DIRECCION), Enter.theValue("Lima").into(CIUDAD),
                Enter.theValue("Lima").into(ESTADO), Enter.theValue("15001").into(CODIGO_POSTAL),
                Enter.theValue("999888777").into(TELEFONO),
                AccionScreenplay.ejecutar(actor -> {
                    String cuenta = (String) actor.recall(CUENTA_PRINCIPAL);
                    Enter.theValue(cuenta).into(CUENTA).performAs(actor);
                    Enter.theValue(cuenta).into(VERIFICAR_CUENTA).performAs(actor);
                    Enter.theValue(pago.monto()).into(MONTO).performAs(actor);
                    SelectFromOptions.byValue(cuenta).from(CUENTA_ORIGEN).performAs(actor);
                }),
                Click.on(BOTON_PAGAR),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
    private PagarServicio() { }
}
