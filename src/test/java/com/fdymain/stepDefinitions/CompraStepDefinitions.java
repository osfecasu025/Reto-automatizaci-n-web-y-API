package com.fdymain.stepDefinitions;

import com.fdymain.models.DatosEnvio;
import com.fdymain.models.TarjetaCredito;
import com.fdymain.models.Usuario;
import com.fdymain.questions.ResultadoCompra;
import com.fdymain.questions.SesionIniciada;
import com.fdymain.tasks.AgregarAlCarrito;
import com.fdymain.tasks.CerrarSesion;
import com.fdymain.tasks.ConfirmarOrden;
import com.fdymain.tasks.DiligenciarDatosEnvio;
import com.fdymain.tasks.IniciarSesion;
import com.fdymain.tasks.IrAlCheckout;
import com.fdymain.tasks.PagarConTarjeta;
import com.fdymain.tasks.SeleccionarProducto;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import java.util.Map;

import static com.fdymain.utils.Constantes.USUARIO_REGISTRADO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

public class CompraStepDefinitions {

    @When("the user logs in with the registered account")
    public void theUserLogsInWithTheRegisteredAccount() {
        Actor actor = theActorInTheSpotlight();
        Usuario usuario = actor.recall(USUARIO_REGISTRADO);
        actor.attemptsTo(
                CerrarSesion.actual(),
                IniciarSesion.con(usuario)
        );
        actor.should(
                seeThat("el usuario con sesion iniciada", SesionIniciada.correoDelUsuario(), equalTo(usuario.email()))
        );
    }

    @When("the user adds the product {string} from category {string} and subcategory {string} to the cart")
    public void theUserAddsTheProductToTheCart(String producto, String categoria, String subcategoria) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarProducto.llamado(producto, categoria, subcategoria),
                AgregarAlCarrito.elProductoSeleccionado()
        );
    }

    @When("the user goes to checkout from the cart")
    public void theUserGoesToCheckoutFromTheCart() {
        theActorInTheSpotlight().attemptsTo(IrAlCheckout.desdeElCarrito());
    }

    @When("the user fills the delivery data")
    public void theUserFillsTheDeliveryData(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(DiligenciarDatosEnvio.con(DatosEnvio.desde(datos)));
    }

    @When("the user pays with credit card")
    public void theUserPaysWithCreditCard(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(PagarConTarjeta.deCredito(TarjetaCredito.desde(datos)));
    }

    @When("the user confirms the order")
    public void theUserConfirmsTheOrder() {
        theActorInTheSpotlight().attemptsTo(ConfirmarOrden.deCompra());
    }

    @Then("the user should see the order message {string}")
    public void theUserShouldSeeTheOrderMessage(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de la orden", ResultadoCompra.mensaje(), equalTo(mensajeEsperado)),
                seeThat("el numero de orden", ResultadoCompra.numeroDeOrden(), startsWith("Order number"))
        );
    }
}
