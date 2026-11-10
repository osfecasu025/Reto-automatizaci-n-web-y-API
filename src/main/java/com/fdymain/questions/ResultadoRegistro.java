package com.fdymain.questions;

import net.serenitybdd.screenplay.Question;

import static com.fdymain.ui.RegistroPage.MENSAJE_RESULTADO;

public final class ResultadoRegistro {

    private ResultadoRegistro() {
    }

    public static Question<String> mensaje() {
        return TextoVisible.de(MENSAJE_RESULTADO);
    }
}
