package com.fdymain.questions;

import net.serenitybdd.screenplay.Question;

import static com.fdymain.ui.CheckoutPage.DETALLE_ORDEN;
import static com.fdymain.ui.CheckoutPage.MENSAJE_ORDEN;

public final class ResultadoCompra {

    private ResultadoCompra() {
    }

    public static Question<String> mensaje() {
        return TextoVisible.de(MENSAJE_ORDEN);
    }

    public static Question<String> numeroDeOrden() {
        return TextoVisible.de(DETALLE_ORDEN);
    }
}
