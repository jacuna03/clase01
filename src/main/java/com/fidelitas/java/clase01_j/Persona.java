/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fidelitas.java.clase01_j;

/**
 *
 * @author jhoel
 */
public class Persona {
    
    private int idPersonal;
    private String nombre;
    private String primerApellisdo;
    private String segundoApellido;
    private int edad;

    public int getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(int idPersonal) {
        this.idPersonal = idPersonal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre;
    }

    public String getPrimerApellisdo() {
        return primerApellisdo;
    }

    public void setPrimerApellisdo(String primerApellisdo) {
        this.primerApellisdo = primerApellisdo;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{" + "idPersonal=" + idPersonal + 
                ", nombre=" + nombre + 
                ", primerApellisdo=" + primerApellisdo + 
                ", segundoApellido=" + segundoApellido + 
                ", edad=" + edad + '}';
    }
      
}
