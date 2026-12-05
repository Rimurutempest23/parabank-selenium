package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import java.time.Duration;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.*;

public class GuardarSaldoNuevaCuenta {
    public static Performable antesDeTransferir() {
        return Task.where("{0} guarda el saldo inicial de la cuenta nueva",
                Click.on(ENLACE_RESUMEN),
                WaitUntil.the(pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.CUENTA_PRINCIPAL, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                AccionScreenplay.ejecutar(actor -> {
                    String id = (String) actor.recall(NUEVA_CUENTA);
                    Target saldo = Target.the("saldo previo de la cuenta nueva")
                            .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='%s']]/td[2]".formatted(id));
                    WaitUntil.the(saldo, isVisible()).forNoMoreThan(Duration.ofSeconds(10)).performAs(actor);
                    String valor = net.serenitybdd.screenplay.questions.Text.of(saldo).answeredBy(actor)
                            .replace("$", "").trim();
                    actor.remember(SALDO_INICIAL, valor);
                })
        );
    }
    private GuardarSaldoNuevaCuenta() { }
}
