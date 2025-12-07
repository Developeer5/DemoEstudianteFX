package com.example.demoestudiantefx.modelo;

public class Estudiante {
    private String nombres;
    private String apellidos;
    private int edad;
    private String email;
    private String direccion;

    public Estudiante(String nombres, String apellidos, int edad, String email, String direccion) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
        this.email = email;
        this.direccion = direccion;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }
}
