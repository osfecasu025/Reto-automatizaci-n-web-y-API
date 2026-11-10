package com.fdymain.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

public class ClicSiAparece implements Interaction {

    private final Target elemento;

    public ClicSiAparece(Target elemento) {
        this.elemento = elemento;
    }

    public static ClicSiAparece en(Target elemento) {
        return Tasks.instrumented(ClicSiAparece.class, elemento);
    }

    @Override
    @Step("{0} hace clic en #elemento si está visible")
    public <T extends Actor> void performAs(T actor) {
        try {
            WebElementFacade boton = elemento.resolveFor(actor);
            boton.withTimeoutOf(Duration.ofSeconds(5)).waitUntilClickable();
            boton.click();
        } catch (Exception noApareció) {
        }
    }
}
