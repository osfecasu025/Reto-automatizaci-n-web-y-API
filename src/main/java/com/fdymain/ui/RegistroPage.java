package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class RegistroPage {

    public static final Target GENERO_MASCULINO = Target.the("opción género masculino").located(By.id("gender-male"));
    public static final Target NOMBRE = Target.the("campo First name").located(By.id("FirstName"));
    public static final Target APELLIDO = Target.the("campo Last name").located(By.id("LastName"));
    public static final Target EMAIL = Target.the("campo Email").located(By.id("Email"));
    public static final Target PASSWORD = Target.the("campo Password").located(By.id("Password"));
    public static final Target CONFIRMAR_PASSWORD = Target.the("campo Confirm password").located(By.id("ConfirmPassword"));
    public static final Target BOTON_REGISTER = Target.the("botón Register").located(By.id("register-button"));

    public static final Target MENSAJE_RESULTADO = Target.the("mensaje de resultado del registro")
            .located(By.cssSelector("div.page-body div.result"));

    private RegistroPage() {
    }
}
