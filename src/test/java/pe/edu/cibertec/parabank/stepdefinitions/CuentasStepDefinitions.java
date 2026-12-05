package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElDetalleDeTransferencia;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import java.math.BigDecimal;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentasStepDefinitions {
    @Given("que {actor} es un cliente registrado en ParaBank")
    public void registraCliente(Actor actor) {
        actor.attemptsTo(AbrirParaBank.enLaPaginaPrincipal(), IrAlRegistro.desdeLaPaginaPrincipal());
        actor.attemptsTo(RegistrarCliente.conDatos(new Cliente("Ana", "Pruebas", "123 Test Street", "Lima",
                "Lima", "15001", "999888777", "123-45-6789", "", "Prueba123", "Prueba123")));
        actor.attemptsTo(CapturarCuentaPrincipal.datosDelResumen());
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreCuenta(String tipo) { theActorInTheSpotlight().attemptsTo(AbrirNuevaCuenta.tipo(tipo)); }

    @Then("debería ver el mensaje {string}")
    public void veMensaje(String mensaje) {
        Target texto = Target.the("mensaje visible: " + mensaje)
                .locatedBy("//*[normalize-space(.)='%s']".formatted(mensaje));
        theActorInTheSpotlight().attemptsTo(Ensure.that(Text.of(texto)).isEqualTo(mensaje));
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiere(String monto) {
        theActorInTheSpotlight().attemptsTo(GuardarSaldoNuevaCuenta.antesDeTransferir(), TransferirFondos.monto(monto));
    }

    @And("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void validaDetalle(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = (String) actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = (String) actor.recall(ClavesMemoria.NUEVA_CUENTA);
        String detalle = monto + " has been transferred from account #" + origen + " to account #" + destino + ".";
        actor.attemptsTo(Ensure.that(ElDetalleDeTransferencia.actual()).isEqualTo(detalle));
    }

    @And("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void validaSaldo(String aumento) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(net.serenitybdd.screenplay.actions.Click.on(PaginaCuentas.ENLACE_RESUMEN));
        String cuenta = (String) actor.recall(ClavesMemoria.NUEVA_CUENTA);
        var saldo = net.serenitybdd.screenplay.targets.Target.the("saldo actualizado")
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='%s']]/td[2]".formatted(cuenta));
        String actual = net.serenitybdd.screenplay.questions.Text.of(saldo).answeredBy(actor).replace("$", "").trim();
        BigDecimal inicial = new BigDecimal(((String) actor.recall(ClavesMemoria.SALDO_INICIAL)).replace(",", ""));
        BigDecimal incremento = new BigDecimal(aumento.replace("$", "").replace(",", ""));
        BigDecimal esperado = inicial.add(incremento).setScale(2);
        actor.attemptsTo(Ensure.that(actual).isEqualTo(esperado.toPlainString()));
    }
}
