package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensajeDePago;
import pe.edu.cibertec.parabank.questions.ElErrorDePago;
import pe.edu.cibertec.parabank.tasks.IntentarPagoConCuentasDistintas;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import java.math.BigDecimal;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {
    @When("paga el recibo del beneficiario con estos datos:")
    public void paga(DataTable tabla) {
        Beneficiario pago = tabla.transpose().asList(Beneficiario.class).getFirst();
        theActorInTheSpotlight().attemptsTo(PagarServicio.alBeneficiario(pago));
    }

    @Then("el pago queda confirmado con título {string}")
    public void veTituloDePago(String esperado) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(net.serenitybdd.screenplay.questions.Text
                .of(pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.TITULO_RESULTADO)).isEqualTo(esperado));
    }

    @And("ve el mensaje de pago para {string} por {string}")
    public void veConfirmacion(String nombre, String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuenta = (String) actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String formateado = new BigDecimal(monto).setScale(2).toPlainString();
        String esperado = "Bill Payment to " + nombre + " in the amount of $" + formateado +
                " from account " + cuenta + " was successful.";
        actor.attemptsTo(Ensure.that(ElMensajeDePago.actual()).isEqualTo(esperado));
    }

    @When("intenta pagar con una cuenta de verificación distinta")
    public void intentaPagoInvalido() { theActorInTheSpotlight().attemptsTo(IntentarPagoConCuentasDistintas.ejecutar()); }

    @Then("ve el error de pago {string}")
    public void veMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElErrorDePago.actual()).isEqualTo(mensaje));
    }
}
