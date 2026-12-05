package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import net.serenitybdd.screenplay.waits.WaitUntil;
import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class AbrirNuevaCuenta {
    public static Performable tipo(String tipo) {
        return Task.where("{0} abre una cuenta " + tipo,
                Click.on(ENLACE_ABRIR),
                WaitUntil.the(TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA),
                AccionScreenplay.ejecutar(actor -> SelectFromOptions.byValue(
                        (String) actor.recall(pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL))
                        .from(CUENTA_ORIGEN_APERTURA).performAs(actor)),
                Click.on(BOTON_ABRIR),
                WaitUntil.the(CUENTA_CREADA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                AccionScreenplay.ejecutar(actor -> actor.remember(pe.edu.cibertec.parabank.utils.ClavesMemoria.NUEVA_CUENTA,
                        net.serenitybdd.screenplay.questions.Text.of(CUENTA_CREADA).answeredBy(actor).trim()))
        );
    }
    private AbrirNuevaCuenta() { }
}
