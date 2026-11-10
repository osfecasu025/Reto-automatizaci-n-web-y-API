package com.fdymain.tasks;

import com.fdymain.interactions.ClicSeguro;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import static com.fdymain.ui.CatalogoPage.*;

public class SeleccionarProducto implements Task {

    private final String categoria;
    private final String subcategoria;
    private final String producto;

    public SeleccionarProducto(String categoria, String subcategoria, String producto) {
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.producto = producto;
    }

    public static SeleccionarProducto llamado(String producto, String categoria, String subcategoria) {
        return Tasks.instrumented(SeleccionarProducto.class, categoria, subcategoria, producto);
    }

    @Override
    @Step("{0} busca el producto #producto en #categoria > #subcategoria")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClicSeguro.en(CATEGORIA.of(categoria)));
        if (subcategoria != null && !subcategoria.isBlank()) {
            actor.attemptsTo(ClicSeguro.en(SUBCATEGORIA.of(subcategoria)));
        }
        actor.attemptsTo(ClicSeguro.en(PRODUCTO.of(producto)));
    }
}
