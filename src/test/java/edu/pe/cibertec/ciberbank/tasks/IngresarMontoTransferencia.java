package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;

public class IngresarMontoTransferencia implements Task {

    private final String monto;

    public IngresarMontoTransferencia(String monto) {
        this.monto = monto;
    }

    public static IngresarMontoTransferencia valor(String monto) {
        return new IngresarMontoTransferencia(monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(TransferenciaScreen.CAMPO_MONTO),
                Enter.theValue(monto)
                        .into(TransferenciaScreen.CAMPO_MONTO),
                OcultarTeclado.siEstaAbierto()
        );
    }
}
