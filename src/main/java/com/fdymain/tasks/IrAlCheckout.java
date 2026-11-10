package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import static com.fdymain.ui.CarritoPage.ACEPTAR_TERMINOS;
import static com.fdymain.ui.CarritoPage.BOTON_CHECKOUT;
import static com.fdymain.ui.HeaderPage.LINK_CARRITO;

public class IrAlCheckout implements Task {

    public static IrAlCheckout desdeElCarrito() {
        return Tasks.instrumented(IrAlCheckout.class);
    }

    @Override
    @Step("{0} entra al carrito y da clic en Checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClicSeguro.en(LINK_CARRITO),
                ClicSeguro.en(ACEPTAR_TERMINOS),
                ClicSeguro.en(BOTON_CHECKOUT)
        );
    }
}
