package com.fdymain.models;

import java.util.Map;

public record DatosEnvio(String pais, String ciudad, String direccion, String codigoPostal, String telefono) {

    public static DatosEnvio desde(Map<String, String> datos) {
        return new DatosEnvio(
                datos.get("country"),
                datos.get("city"),
                datos.get("address"),
                datos.get("zipCode"),
                datos.get("phone"));
    }
}
