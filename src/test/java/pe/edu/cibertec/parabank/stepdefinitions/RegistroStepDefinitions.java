package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElErrorDeRegistro;
import pe.edu.cibertec.parabank.questions.ElMensajeDeRegistro;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {
    @When("completa el formulario de registro:")
    public void completaFormulario(DataTable tabla) {
        Cliente cliente = tabla.transpose().asList(Cliente.class).getFirst();
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conDatos(cliente));
    }

    @Then("confirma el título de bienvenida del usuario generado")
    public void confirmaBienvenida() {
        String usuario = (String) theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuario));
    }

    @And("ve el mensaje {string}")
    public void veMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElMensajeDeRegistro.actual()).isEqualTo(mensaje));
    }

    @Then("ve el error {string}")
    public void veError(String error) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElErrorDeRegistro.queContiene(error)).isEqualTo(error));
    }
}
