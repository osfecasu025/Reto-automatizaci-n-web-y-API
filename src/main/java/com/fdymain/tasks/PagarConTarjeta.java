package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import com.fdymain.models.TarjetaCredito;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.fdymain.ui.CheckoutPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagarConTarjeta implements Task {

    private final TarjetaCredito tarjeta;

    public PagarConTarjeta(TarjetaCredito tarjeta) {
        this.tarjeta = tarjeta;
    }

    public static PagarConTarjeta deCredito(TarjetaCredito tarjeta) {
        return Tasks.instrumented(PagarConTarjeta.class, tarjeta);
    }

    @Override
    @Step("{0} paga con la tarjeta #tarjeta")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClicSeguro.en(PAGO_TARJETA_CREDITO),
                ClicSeguro.en(CONTINUAR_METODO_PAGO),
                WaitUntil.the(TIPO_TARJETA, isVisible()).forNoMoreThan(20).seconds(),
                SelectFromOptions.byVisibleText(tarjeta.tipo()).from(TIPO_TARJETA),
                Enter.theValue(tarjeta.titular()).into(TITULAR),
                Enter.theValue(tarjeta.numero()).into(NUMERO_TARJETA),
                SelectFromOptions.byVisibleText(tarjeta.mes()).from(MES_EXPIRACION),
                SelectFromOptions.byVisibleText(tarjeta.anio()).from(ANIO_EXPIRACION),
                Enter.theValue(tarjeta.codigo()).into(CODIGO_TARJETA),
                ClicSeguro.en(CONTINUAR_INFO_PAGO)
        );
    }
}
