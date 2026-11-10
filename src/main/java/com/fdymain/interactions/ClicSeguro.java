package com.fdymain.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class ClicSeguro implements Interaction {

    private final Target elemento;

    public ClicSeguro(Target elemento) {
        this.elemento = elemento;
    }

    public static ClicSeguro en(Target elemento) {
        return Tasks.instrumented(ClicSeguro.class, elemento);
    }

    @Override
    @Step("{0} hace clic en #elemento")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(elemento, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(elemento)
        );
    }
}
