package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.parabank.interactions.AccionScreenplay;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente {
    private static final Logger LOG = LoggerFactory.getLogger(RegistrarCliente.class);

    public static Performable conDatos(Cliente cliente) {
        String usuario = cliente.usuario().isBlank() ? DatosDePrueba.usuarioAleatorio() : cliente.usuario();
        Cliente datos = new Cliente(cliente.nombre(), cliente.apellido(), cliente.direccion(), cliente.ciudad(),
                cliente.estado(), cliente.codigoPostal(), cliente.telefono(), cliente.ssn(), usuario,
                cliente.clave(), cliente.confirmacion());
        return Task.where("{0} registra un cliente nuevo",
                AccionScreenplay.ejecutar(actor -> {
                    actor.remember(ClavesMemoria.USUARIO, usuario);
                    LOG.info("Usuario de prueba generado: {}", usuario);
                }),
                Enter.theValue(datos.nombre()).into(NOMBRE), Enter.theValue(datos.apellido()).into(APELLIDO),
                Enter.theValue(datos.direccion()).into(DIRECCION), Enter.theValue(datos.ciudad()).into(CIUDAD),
                Enter.theValue(datos.estado()).into(ESTADO), Enter.theValue(datos.codigoPostal()).into(CODIGO_POSTAL),
                Enter.theValue(datos.telefono()).into(TELEFONO), Enter.theValue(datos.ssn()).into(SSN),
                Enter.theValue(usuario).into(USUARIO), Enter.theValue(datos.clave()).into(CLAVE),
                Enter.theValue(datos.confirmacion()).into(CONFIRMACION), Click.on(REGISTRAR),
                WaitUntil.the(TITULO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private RegistrarCliente() { }
}
