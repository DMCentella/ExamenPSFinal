package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.*;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConstanciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void queInicioSesionConElUsuario(
            String actor,
            String usuario) {

        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Cuando("transfiere {string} al beneficiario {string}")
    public void transfiereAlBeneficiario(String monto, String beneficiario) {

        theActorInTheSpotlight().attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                SeleccionarBeneficiario.llamado(beneficiario),
                IngresarMontoTransferencia.valor(monto),
                ContinuarTransferencia.ahora()
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void aceptaElDialogoDeConfirmacion() {

        theActorInTheSpotlight().attemptsTo(
                AceptarConfirmacion.ahora()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberiaVerUnNumeroDeOperacionGenerado() {

        theActorInTheSpotlight().should(
                seeThat(
                        "el número de operación",
                        TextoDe.el(ConstanciaScreen.NUMERO_OPERACION),
                        not(emptyOrNullString())
                )
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void elSaldoDeberiaQuedarEn(String saldo) {

        theActorInTheSpotlight().should(
                seeThat(
                        "el saldo actualizado",
                        TextoDe.el(ConstanciaScreen.SALDO_ACTUALIZADO),
                        is(saldo)
                )
        );
    }

    @Cuando("intenta transferir {string} al beneficiario {string}")
    public void intentaTransferirAlBeneficiario(String monto, String beneficiario) {

        theActorInTheSpotlight().attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                SeleccionarBeneficiario.llamado(beneficiario),
                IngresarMontoTransferencia.valor(monto),
                ContinuarTransferencia.ahora()
        );
    }

    @Entonces("debería ver el mensaje de error de transferencia {string}")
    public void deberiaVerElMensajeDeErrorDeTransferencia(String mensaje) {

        theActorInTheSpotlight().should(
                seeThat(
                        "el error de transferencia",
                        TextoDe.el(TransferenciaScreen.ERROR_TRANSFERENCIA),
                        is(mensaje)
                )
        );
    }
}