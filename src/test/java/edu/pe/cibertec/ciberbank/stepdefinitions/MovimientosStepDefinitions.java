package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.*;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import net.serenitybdd.screenplay.ensure.Ensure;

public class MovimientosStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }



    @Cuando("abre la pantalla de movimientos")
    public void abreLaPantallaDeMovimientos() {

        theActorInTheSpotlight().attemptsTo(
                AbrirMovimientos.desdeElDashboard()
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberiaVerElContador(String contador) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        MovimientosScreen.CONTADOR_MOVIMIENTOS
                ).text().isEqualTo(contador)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplazaLaListaHastaElFinal() {

        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaElFinal()
        );
    }
}