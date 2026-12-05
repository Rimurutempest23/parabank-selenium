package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.ParameterType;
import io.cucumber.java.DataTableType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.models.Beneficiario;

import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(Map<String, String> datos) {
        return new Cliente(datos.get("nombre"), datos.get("apellido"), datos.get("direccion"),
                datos.get("ciudad"), datos.get("estado"), datos.get("codigoPostal"), datos.get("telefono"),
                datos.get("ssn"), datos.getOrDefault("usuario", ""), datos.get("clave"), datos.get("confirmacion"));
    }

    @DataTableType
    public Beneficiario beneficiario(Map<String, String> datos) {
        return new Beneficiario(datos.getOrDefault("beneficiario", ""), datos.getOrDefault("monto", ""));
    }
}
