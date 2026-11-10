package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import static com.fdymain.ui.HeaderPage.LINK_LOGOUT;

public class CerrarSesion implements Task {

    public static CerrarSesion actual() {
        return Tasks.instrumented(CerrarSesion.class);
    }

    @Override
    @Step("{0} cierra la sesión")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClicSeguro.en(LINK_LOGOUT));
    }
}
