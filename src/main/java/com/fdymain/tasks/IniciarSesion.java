package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import com.fdymain.models.Usuario;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static com.fdymain.ui.HeaderPage.LINK_LOGIN;
import static com.fdymain.ui.LoginPage.*;

public class IniciarSesion implements Task {

    private final Usuario usuario;

    public IniciarSesion(Usuario usuario) {
        this.usuario = usuario;
    }

    public static IniciarSesion con(Usuario usuario) {
        return Tasks.instrumented(IniciarSesion.class, usuario);
    }

    @Override
    @Step("{0} inicia sesión con #usuario")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClicSeguro.en(LINK_LOGIN),
                Enter.theValue(usuario.email()).into(EMAIL),
                Enter.theValue(usuario.password()).into(PASSWORD),
                ClicSeguro.en(BOTON_LOGIN)
        );
    }
}
