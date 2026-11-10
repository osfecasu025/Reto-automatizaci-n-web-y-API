package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CatalogoPage {

    public static final Target CATEGORIA = Target.the("categoría {0}")
            .locatedBy("//ul[@class='top-menu']/li/a[normalize-space()='{0}']");
    public static final Target SUBCATEGORIA = Target.the("subcategoría {0}")
            .locatedBy("//div[@class='sub-category-item']//h2/a[normalize-space()='{0}']");
    public static final Target PRODUCTO = Target.the("producto {0}")
            .locatedBy("//h2[@class='product-title']/a[normalize-space()='{0}']");

    public static final Target BOTON_AGREGAR_CARRITO = Target.the("botón Add to cart")
            .located(By.cssSelector("div.add-to-cart input[id^='add-to-cart-button']"));
    public static final Target NOTIFICACION = Target.the("notificación de producto agregado")
            .located(By.cssSelector("#bar-notification p.content"));
    public static final Target CERRAR_NOTIFICACION = Target.the("cerrar notificación")
            .located(By.cssSelector("#bar-notification span.close"));

    private CatalogoPage() {
    }
}
