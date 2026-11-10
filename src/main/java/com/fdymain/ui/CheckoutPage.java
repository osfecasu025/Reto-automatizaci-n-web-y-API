package com.fdymain.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CheckoutPage {

    public static final Target PAIS = Target.the("lista Country").located(By.id("BillingNewAddress_CountryId"));
    public static final Target CIUDAD = Target.the("campo City").located(By.id("BillingNewAddress_City"));
    public static final Target DIRECCION = Target.the("campo Address 1").located(By.id("BillingNewAddress_Address1"));
    public static final Target CODIGO_POSTAL = Target.the("campo Zip / postal code").located(By.id("BillingNewAddress_ZipPostalCode"));
    public static final Target TELEFONO = Target.the("campo Phone number").located(By.id("BillingNewAddress_PhoneNumber"));
    public static final Target CONTINUAR_FACTURACION = Target.the("Continue de Billing address")
            .located(By.cssSelector("#billing-buttons-container input.button-1"));

    public static final Target CONTINUAR_DIRECCION_ENVIO = Target.the("Continue de Shipping address")
            .located(By.cssSelector("#shipping-buttons-container input.button-1"));

    public static final Target CONTINUAR_METODO_ENVIO = Target.the("Continue de Shipping method")
            .located(By.cssSelector("#shipping-method-buttons-container input.button-1"));

    public static final Target PAGO_TARJETA_CREDITO = Target.the("opción de pago Credit Card")
            .locatedBy("//input[@name='paymentmethod' and @id=//label[normalize-space()='Credit Card']/@for]");
    public static final Target CONTINUAR_METODO_PAGO = Target.the("Continue de Payment method")
            .located(By.cssSelector("#payment-method-buttons-container input.button-1"));

    public static final Target TIPO_TARJETA = Target.the("lista Select credit card").located(By.id("CreditCardType"));
    public static final Target TITULAR = Target.the("campo Cardholder name").located(By.id("CardholderName"));
    public static final Target NUMERO_TARJETA = Target.the("campo Card number").located(By.id("CardNumber"));
    public static final Target MES_EXPIRACION = Target.the("lista mes de expiración").located(By.id("ExpireMonth"));
    public static final Target ANIO_EXPIRACION = Target.the("lista año de expiración").located(By.id("ExpireYear"));
    public static final Target CODIGO_TARJETA = Target.the("campo Card code").located(By.id("CardCode"));
    public static final Target CONTINUAR_INFO_PAGO = Target.the("Continue de Payment information")
            .located(By.cssSelector("#payment-info-buttons-container input.button-1"));

    public static final Target BOTON_CONFIRMAR = Target.the("botón Confirm")
            .located(By.cssSelector("#confirm-order-buttons-container input.button-1"));

    public static final Target MENSAJE_ORDEN = Target.the("mensaje de orden procesada")
            .located(By.cssSelector("div.order-completed div.title strong"));
    public static final Target DETALLE_ORDEN = Target.the("número de orden")
            .located(By.cssSelector("div.order-completed ul.details li"));

    private CheckoutPage() {
    }
}
