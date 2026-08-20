package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferenciaScreen {

    private static final String PAQUETE =
            "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("desplegable de beneficiarios")
                    .located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target CAMPO_MONTO =
            Target.the("campo monto")
                    .located(By.id(PAQUETE + "inp_monto"));

    public static final Target CAMPO_CONCEPTO =
            Target.the("campo concepto")
                    .located(By.id(PAQUETE + "inp_concepto"));

    public static final Target SALDO_DISPONIBLE =
            Target.the("saldo disponible")
                    .located(By.id(PAQUETE + "lbl_saldo_disponible"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón continuar")
                    .located(By.id(PAQUETE + "btn_continuar"));

    public static final Target NUMERO_OPERACION =
            Target.the("número de operación")
                    .located(By.id(PAQUETE + "lbl_numero_operacion"));

    public static final Target OPERACION_EXITOSA =
            Target.the("mensaje de operación exitosa")
                    .located(By.id(PAQUETE + "lbl_operacion_exitosa"));

    public static final Target ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia")
                    .located(By.id(PAQUETE + "err_transferencia"));

    public static final Target BOTON_IR_INICIO =
            Target.the("botón ir al inicio")
                    .located(By.id(PAQUETE + "btn_ir_inicio"));

    public static Target opcionDelBeneficiario(String beneficiario) {
        return Target.the("beneficiario: " + beneficiario)
                .located(By.xpath(
                        "//android.widget.TextView[" +
                                "@resource-id='" + PAQUETE + "lbl_spinner_opcion' " +
                                "and contains(@text,'" + beneficiario + "')]"
                ));
    }
}
