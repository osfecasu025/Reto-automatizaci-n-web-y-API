package com.fdymain.stepDefinitions;

import com.fdymain.models.Usuario;
import com.fdymain.questions.ResultadoRegistro;
import com.fdymain.tasks.AbrirTienda;
import com.fdymain.tasks.RegistrarUsuario;
import com.fdymain.utils.GenerarDatos;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import static com.fdymain.utils.Constantes.USUARIO_REGISTRADO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class RegistroStepDefinitions {

    @Given("the user opens Demo Web Shop")
    public void theUserOpensDemoWebShop() {
        theActorCalled("Cliente").wasAbleTo(AbrirTienda.demoWebShop());
    }

    @When("the user registers with valid data")
    public void theUserRegistersWithValidData() {
        Usuario usuario = GenerarDatos.usuarioNuevo();
        Actor actor = theActorInTheSpotlight();
        actor.remember(USUARIO_REGISTRADO, usuario);
        actor.attemptsTo(RegistrarUsuario.con(usuario));
    }

    @Then("the user should see the registration message {string}")
    public void theUserShouldSeeTheRegistrationMessage(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de registro", ResultadoRegistro.mensaje(), equalTo(mensajeEsperado))
        );
    }
}
