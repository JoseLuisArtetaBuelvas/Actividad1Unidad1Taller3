/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller3;

/**
 *
 * @author Zaduke
 */
public class EjemploIncorrecto {
    int atributoNoStatico = 10;
    
    // ESTO DA ERROR DE COMPILACIÓN
    /*
    public static void metodoIncorrecto() {
        System.out.println(atributoNoStatico); 
        atributoNoStatico = 20;
    }
    */
    
    // VERSIÓN CORREGIDA
    public static void metodoCorregido() {
        EjemploIncorrecto objeto = new EjemploIncorrecto();
        System.out.println(objeto.atributoNoStatico);
        objeto.atributoNoStatico = 20;
    }
}
