package com.fdymain.models;

public record Usuario(String nombre, String apellido, String email, String password) {

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + email + ")";
    }
}
