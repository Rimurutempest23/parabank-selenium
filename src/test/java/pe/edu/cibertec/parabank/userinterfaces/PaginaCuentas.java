package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCuentas {
    public static final Target ENLACE_RESUMEN = Target.the("enlace Accounts Overview").locatedBy("//div[@id='leftPanel']//a[contains(@href,'overview.htm')]");
    public static final Target ENLACE_ABRIR = Target.the("enlace Open New Account").locatedBy("//div[@id='leftPanel']//a[contains(@href,'openaccount.htm')]");
    public static final Target ENLACE_TRANSFERIR = Target.the("enlace Transfer Funds").locatedBy("//div[@id='leftPanel']//a[contains(@href,'transfer.htm')]");
    public static final Target CUENTA_PRINCIPAL = Target.the("primera cuenta del resumen").locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");
    public static final Target SALDO_PRINCIPAL = Target.the("saldo de la cuenta seleccionada").locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[2]");
    public static final Target TIPO_CUENTA = Target.the("tipo de nueva cuenta").locatedBy("//*[@id='openAccountForm']//select[@id='type']");
    public static final Target CUENTA_ORIGEN_APERTURA = Target.the("cuenta para apertura").locatedBy("//*[@id='openAccountForm']//select[@id='fromAccountId']");
    public static final Target BOTON_ABRIR = Target.the("abrir cuenta").locatedBy("//*[@id='openAccountForm']//input[@value='Open New Account']");
    public static final Target CUENTA_CREADA = Target.the("número de cuenta nueva").locatedBy("//*[@id='newAccountId']");
    public static final Target MENSAJE_APERTURA = Target.the("resultado de apertura").locatedBy("//*[@id='openAccountResult']//h1[contains(@class,'title')]");
    public static final Target MONTO = Target.the("monto a transferir").locatedBy("//*[@id='amount']");
    public static final Target ORIGEN = Target.the("cuenta de origen").locatedBy("//*[@id='fromAccountId']");
    public static final Target DESTINO = Target.the("cuenta de destino").locatedBy("//*[@id='toAccountId']");
    public static final Target BOTON_TRANSFERIR = Target.the("transferir fondos").locatedBy("//*[@id='transferForm']//input[@type='submit']");
    public static final Target MENSAJE_TRANSFERENCIA = Target.the("resultado de transferencia").locatedBy("//*[@id='showResult']//h1[contains(@class,'title')]");
    public static final Target DETALLE_TRANSFERENCIA = Target.the("detalle de transferencia").locatedBy("//*[@id='showResult']/p[1]");
    public static final Target SALDO_CUENTA_NUEVA = Target.the("saldo de cuenta nueva").locatedBy("//table[@id='accountTable']/tbody/tr/td[1]/a");
    private PaginaCuentas() { }
}
