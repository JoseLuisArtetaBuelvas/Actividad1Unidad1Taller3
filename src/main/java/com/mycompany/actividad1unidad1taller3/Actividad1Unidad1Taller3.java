/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad1taller3;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad1Taller3 {

    public static void main(String[] args) {
        Coche coche1 = new Coche("Toyota", "Corolla");
        Coche coche2 = new Coche("Honda", "Civic");
        Coche coche3 = new Coche("Ford", "Focus");
        
        Coche.mostrarContador();
        
        // Prueba Ejercicio 2
        System.out.println("\nOperaciones matemáticas:");
        System.out.println("Suma: " + Matematicas.suma(15, 25));
        System.out.println("Resta: " + Matematicas.resta(30, 12));
        System.out.println("Multiplicación: " + Matematicas.multiplicacion(6, 7));
        System.out.println("División: " + Matematicas.division(20, 4));
        
        // Prueba Ejercicio 3
        System.out.println("\nEjemplo corregido:");
        EjemploIncorrecto.metodoCorregido();

    }
}
