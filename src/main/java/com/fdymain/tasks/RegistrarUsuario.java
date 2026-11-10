package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import com.fdymain.models.Usuario;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static com.fdymain.ui.HeaderPage.LINK_REGISTER;
import static com.fdymain.ui.RegistroPage.*;

public class RegistrarUsuario implements Task {

    private final Usuario usuario;

    public RegistrarUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public static RegistrarUsuario con(Usuario usuario) {
        return Tasks.instrumented(RegistrarUsuario.class, usuario);
    }

    @Override
    @Step("{0} se registra como #usuario")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClicSeguro.en(LINK_REGISTER),
                ClicSeguro.en(GENERO_MASCULINO),
                Enter.theValue(usuario.nombre()).into(NOMBRE),
                Enter.theValue(usuario.apellido()).into(APELLIDO),
                Enter.theValue(usuario.email()).into(EMAIL),
                Enter.theValue(usuario.password()).into(PASSWORD),
                Enter.theValue(usuario.password()).into(CONFIRMAR_PASSWORD),
                ClicSeguro.en(BOTON_REGISTER)
        );
    }
}
