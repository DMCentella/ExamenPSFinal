package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PerfilScreen {

    private static final String PAQUETE =
            "edu.pe.cibertec.ciberbank:id/";

    private PerfilScreen() {
    }

    public static final Target BOTON_MENU =
            Target.the("botón del menú")
                    .located(By.id(PAQUETE + "btn_menu"));

    public static final Target BOTON_NAV_PERFIL =
            Target.the("opción Perfil del menú")
                    .located(By.id(PAQUETE + "btn_nav_perfil"));

    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón cerrar sesión")
                    .located(By.id(PAQUETE + "btn_cerrar_sesion"));
}