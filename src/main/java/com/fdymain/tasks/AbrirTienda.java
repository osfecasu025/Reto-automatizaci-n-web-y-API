package com.fdymain.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static com.fdymain.utils.Constantes.URL_DEMO_WEB_SHOP;

public class AbrirTienda implements Task {

    public static AbrirTienda demoWebShop() {
        return Tasks.instrumented(AbrirTienda.class);
    }

    @Override
    @Step("{0} abre la tienda Demo Web Shop")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(URL_DEMO_WEB_SHOP));
    }
}
