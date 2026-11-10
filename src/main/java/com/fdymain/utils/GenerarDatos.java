package com.fdymain.utils;

import com.fdymain.models.Usuario;

import java.util.concurrent.ThreadLocalRandom;

public final class GenerarDatos {

    private static final String[] NOMBRES = {"Juan", "Laura", "Andres", "Camila", "Maria"};
    private static final String[] APELLIDOS = {"Perez", "Gomez", "Rodriguez", "Martinez", "Lopez"};

    private GenerarDatos() {
    }

    public static Usuario usuarioNuevo() {
        String marcaDeTiempo = String.valueOf(System.currentTimeMillis());
        String nombre = NOMBRES[ThreadLocalRandom.current().nextInt(NOMBRES.length)];
        String apellido = APELLIDOS[ThreadLocalRandom.current().nextInt(APELLIDOS.length)];
        String email = "reto." + marcaDeTiempo + "@pruebas.com";
        String password = "Reto" + marcaDeTiempo.substring(marcaDeTiempo.length() - 6) + "*";
        return new Usuario(nombre, apellido, email, password);
    }
}
