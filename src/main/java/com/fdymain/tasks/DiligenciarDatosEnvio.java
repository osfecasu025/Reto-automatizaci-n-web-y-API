package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import com.fdymain.interactions.ClicSiAparece;
import com.fdymain.models.DatosEnvio;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.fdymain.ui.CheckoutPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DiligenciarDatosEnvio implements Task {

    private final DatosEnvio datos;

    public DiligenciarDatosEnvio(DatosEnvio datos) {
        this.datos = datos;
    }

    public static DiligenciarDatosEnvio con(DatosEnvio datos) {
        return Tasks.instrumented(DiligenciarDatosEnvio.class, datos);
    }

    @Override
    @Step("{0} diligencia los datos de entrega en #datos")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(PAIS, isVisible()).forNoMoreThan(20).seconds(),
                SelectFromOptions.byVisibleText(datos.pais()).from(PAIS),
                Enter.theValue(datos.ciudad()).into(CIUDAD),
                Enter.theValue(datos.direccion()).into(DIRECCION),
                Enter.theValue(datos.codigoPostal()).into(CODIGO_POSTAL),
                Enter.theValue(datos.telefono()).into(TELEFONO),
                ClicSeguro.en(CONTINUAR_FACTURACION),
                ClicSiAparece.en(CONTINUAR_DIRECCION_ENVIO),
                ClicSeguro.en(CONTINUAR_METODO_ENVIO)
        );
    }
}
