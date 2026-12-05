package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {
    public static final Target TITULO = Target.the("título del registro o bienvenida")
            .locatedBy("//div[@id='rightPanel']//h1[contains(@class,'title')]");
    public static final Target MENSAJE = Target.the("mensaje de resultado")
            .locatedBy("//div[@id='rightPanel']//p");
    public static final Target NOMBRE = Target.the("nombre").locatedBy("//input[@id='customer.firstName']");
    public static final Target APELLIDO = Target.the("apellido").locatedBy("//input[@id='customer.lastName']");
    public static final Target DIRECCION = Target.the("dirección").locatedBy("//input[@id='customer.address.street']");
    public static final Target CIUDAD = Target.the("ciudad").locatedBy("//input[@id='customer.address.city']");
    public static final Target ESTADO = Target.the("estado").locatedBy("//input[@id='customer.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("código postal").locatedBy("//input[@id='customer.address.zipCode']");
    public static final Target TELEFONO = Target.the("teléfono").locatedBy("//input[@id='customer.phoneNumber']");
    public static final Target SSN = Target.the("seguro social").locatedBy("//input[@id='customer.ssn']");
    public static final Target USUARIO = Target.the("usuario").locatedBy("//input[@id='customer.username']");
    public static final Target CLAVE = Target.the("contraseña").locatedBy("//input[@id='customer.password']");
    public static final Target CONFIRMACION = Target.the("confirmación de contraseña")
            .locatedBy("//input[@id='repeatedPassword']");
    public static final Target REGISTRAR = Target.the("botón Register").locatedBy("//*[@id='customerForm']//input[@type='submit']");
    public static final Target ERROR_NOMBRE = Target.the("error del nombre").locatedBy("//*[@id='customer.firstName.errors']");
    public static final Target ERROR_SSN = Target.the("error del seguro social").locatedBy("//*[@id='customer.ssn.errors']");
    public static final Target ERROR_CONFIRMACION = Target.the("error de confirmación")
            .locatedBy("//*[@id='repeatedPassword.errors']");

    private PaginaRegistro() {
    }
}
