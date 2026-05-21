/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fidelitas.java.clase01_j;

/**
 *
 * @author jhoel
 */
public class Clase01_J {

    public static void main(String[] args) {
       
        String estadio = "Santiago Bernabeu";
                
        Equipo equipo1 = new Equipo("Real Madrid","Madrid",1902, estadio, 36);
        
        Equipo equipo2 = new Equipo ("FC Barcelona","Barcelona",1899,"Camp Nou");
        
        System.out.println("Cantidad Titulos Equipo 1");
        System.out.println(equipo1.getCantidadTitulos());
        
        System.out.println("Cantidad Titulos Equipo 1:" + equipo1.getCantidadTitulos());
        
        System.out.println("Cantidad Titulos Equipo 2");
        System.out.println(equipo2.getCantidadTitulos());
        
        equipo2.setCantidadTitulos(26);
        
        System.out.println("Cantidad Titulos Equipo 2");
        System.out.println(equipo2.getCantidadTitulos());
        
        System.out.println(equipo1.toString());
        System.out.println(equipo2);
    }
}
