package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginPage {

    public static final Target EMAIL = Target.the("campo Email del login").located(By.id("Email"));
    public static final Target PASSWORD = Target.the("campo Password del login").located(By.id("Password"));
    public static final Target BOTON_LOGIN = Target.the("botón Log in").located(By.cssSelector("input.login-button"));

    private LoginPage() {
    }
}
