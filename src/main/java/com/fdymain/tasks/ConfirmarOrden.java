package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import static com.fdymain.ui.CheckoutPage.BOTON_CONFIRMAR;

public class ConfirmarOrden implements Task {

    public static ConfirmarOrden deCompra() {
        return Tasks.instrumented(ConfirmarOrden.class);
    }

    @Override
    @Step("{0} confirma la orden")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClicSeguro.en(BOTON_CONFIRMAR));
    }
}
