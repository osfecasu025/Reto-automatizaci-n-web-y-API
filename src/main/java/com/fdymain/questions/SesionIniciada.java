package com.fdymain.questions;

import net.serenitybdd.screenplay.Question;

import static com.fdymain.ui.HeaderPage.CORREO_USUARIO;

public final class SesionIniciada {

    private SesionIniciada() {
    }

    public static Question<String> correoDelUsuario() {
        return TextoVisible.de(CORREO_USUARIO);
    }
}
