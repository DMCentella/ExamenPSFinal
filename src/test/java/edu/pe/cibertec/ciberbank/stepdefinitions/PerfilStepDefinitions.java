package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.*;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PerfilStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Cuando("abre el perfil desde el menú")
    public void abreElPerfilDesdeElMenu() {
        theActorInTheSpotlight().attemptsTo(
                AbrirPerfil.desdeElDashboard()
        );
    }

    @Cuando("cierra sesión")
    public void cierraSesion() {
        theActorInTheSpotlight().attemptsTo(
                CerrarSesion.ahora()
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed()
        );
    }

    @Cuando("presiona el botón atrás del sistema")
    public void presionaElBotonAtrasDelSistema() {
        theActorInTheSpotlight().attemptsTo(
                PresionarAtras.delSistema()
        );
    }

    @Entonces("no debería volver al dashboard")
    public void noDeberiaVolverAlDashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DashboardScreen.SALUDO).isNotDisplayed()
        );
    }
}