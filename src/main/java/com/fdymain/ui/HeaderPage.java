package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class HeaderPage {

    public static final Target LINK_REGISTER = Target.the("enlace Register")
            .located(By.className("ico-register"));
    public static final Target LINK_LOGIN = Target.the("enlace Log in")
            .located(By.className("ico-login"));
    public static final Target LINK_LOGOUT = Target.the("enlace Log out")
            .located(By.className("ico-logout"));
    public static final Target CORREO_USUARIO = Target.the("correo del usuario en el encabezado")
            .located(By.cssSelector("div.header-links a.account"));
    public static final Target LINK_CARRITO = Target.the("enlace Shopping cart")
            .located(By.cssSelector("#topcartlink a.ico-cart"));

    private HeaderPage() {
    }
}
