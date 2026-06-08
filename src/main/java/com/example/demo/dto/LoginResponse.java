package com.example.demo.dto;

public class LoginResponse {

    private String token;
    private String tipo;
    private String email;
    private String perfil;

    public LoginResponse(String token, String tipo, String email, String perfil) {
        this.token = token;
        this.tipo = tipo;
        this.email = email;
        this.perfil = perfil;
    }

    public String getToken() {
        return token;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEmail() {
        return email;
    }

    public String getPerfil() {
        return perfil;
    }
}