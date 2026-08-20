package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AbrirPerfil implements Task {

    public static AbrirPerfil desdeElDashboard() {
        return new AbrirPerfil();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PerfilScreen.BOTON_MENU),
                Click.on(PerfilScreen.BOTON_NAV_PERFIL)
        );
    }
}