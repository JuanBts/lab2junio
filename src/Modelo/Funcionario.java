package Modelo;

import java.time.LocalTime;

public class Funcionario{

    private String rut;
    private String nombre;
    private LocalTime hora;

    public Funcionario(String rut, String nombre, LocalTime hora) {
        this.rut = rut;
        this.nombre = nombre;
        this.hora = hora;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalTime getHora() {
        return hora;
    }
}