package com.fdymain.models;

import java.util.Map;

public record TarjetaCredito(String tipo, String titular, String numero, String mes, String anio, String codigo) {

    public static TarjetaCredito desde(Map<String, String> datos) {
        return new TarjetaCredito(
                datos.get("type"),
                datos.get("holder"),
                datos.get("number"),
                datos.get("month"),
                datos.get("year"),
                datos.get("code"));
    }

    @Override
    public String toString() {
        return tipo + " terminada en " + numero.substring(numero.length() - 4);
    }
}
