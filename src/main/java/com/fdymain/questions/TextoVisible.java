package com.fdymain.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class TextoVisible implements Question<String> {

    private final Target elemento;

    public TextoVisible(Target elemento) {
        this.elemento = elemento;
    }

    public static TextoVisible de(Target elemento) {
        return new TextoVisible(elemento);
    }

    @Override
    public String answeredBy(Actor actor) {
        return elemento.resolveFor(actor).waitUntilVisible().getText().trim();
    }

    @Override
    public String toString() {
        return "el texto de " + elemento;
    }
}
