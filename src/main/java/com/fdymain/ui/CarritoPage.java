package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CarritoPage {

    public static final Target ACEPTAR_TERMINOS = Target.the("casilla de términos de servicio")
            .located(By.id("termsofservice"));
    public static final Target BOTON_CHECKOUT = Target.the("botón Checkout").located(By.id("checkout"));

    private CarritoPage() {
    }
}
