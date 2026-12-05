package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {
    public static final Target ENLACE_PAGAR = Target.the("enlace Bill Pay").locatedBy("//div[@id='leftPanel']//a[contains(@href,'billpay.htm')]");
    public static final Target BENEFICIARIO = Target.the("nombre del beneficiario").locatedBy("//input[@name='payee.name']");
    public static final Target DIRECCION = Target.the("dirección del beneficiario").locatedBy("//input[@name='payee.address.street']");
    public static final Target CIUDAD = Target.the("ciudad del beneficiario").locatedBy("//input[@name='payee.address.city']");
    public static final Target ESTADO = Target.the("estado del beneficiario").locatedBy("//input[@name='payee.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("código postal del beneficiario").locatedBy("//input[@name='payee.address.zipCode']");
    public static final Target TELEFONO = Target.the("teléfono del beneficiario").locatedBy("//input[@name='payee.phoneNumber']");
    public static final Target CUENTA = Target.the("número de cuenta destino").locatedBy("//input[@name='payee.accountNumber']");
    public static final Target VERIFICAR_CUENTA = Target.the("confirmación de cuenta").locatedBy("//input[@name='verifyAccount']");
    public static final Target MONTO = Target.the("monto del recibo").locatedBy("//input[@name='amount']");
    public static final Target CUENTA_ORIGEN = Target.the("cuenta desde la que se paga").locatedBy("//select[@name='fromAccountId']");
    public static final Target BOTON_PAGAR = Target.the("enviar pago").locatedBy("//*[@id='billpayForm']//input[@value='Send Payment']");
    public static final Target TITULO_RESULTADO = Target.the("título del resultado de pago").locatedBy("//*[@id='billpayResult']//h1[contains(@class,'title')]");
    public static final Target MENSAJE_RESULTADO = Target.the("confirmación del pago").locatedBy("//*[@id='billpayResult']//p");
    public static final Target ERROR_CUENTA = Target.the("error de cuenta no coincidente").locatedBy("//*[@id='validationModel-verifyAccount-mismatch']");
    private PaginaPagos() { }
}
