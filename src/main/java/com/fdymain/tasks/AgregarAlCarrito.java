package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import com.fdymain.interactions.ClicSiAparece;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.fdymain.ui.CatalogoPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarAlCarrito implements Task {

    public static AgregarAlCarrito elProductoSeleccionado() {
        return Tasks.instrumented(AgregarAlCarrito.class);
    }

    @Override
    @Step("{0} agrega el producto al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClicSeguro.en(BOTON_AGREGAR_CARRITO),
                WaitUntil.the(NOTIFICACION, isVisible()).forNoMoreThan(15).seconds(),
                ClicSiAparece.en(CERRAR_NOTIFICACION)
        );
    }
}
