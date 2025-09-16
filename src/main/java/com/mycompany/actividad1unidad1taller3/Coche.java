/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller3;

/**
 *
 * @author Zaduke
 */
public class Coche {
    String marca;
    String modelo;
    static int contadorCoches = 0;
    
    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        contadorCoches++;
    }
    
    public static void mostrarContador() {
        System.out.println("Se han creado " + contadorCoches + " coches");
    }
}
