/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lvpmgje.grafo_fx.estructuraslineales.colas;

public class PruebaCola {

    public static void main(String[] args) {

        Cola cola = new Cola();

        cola.encolar(10);
        cola.encolar(20);
        cola.encolar(30);

        System.out.println("Cola inicial:");
        cola.mostrar();

        System.out.println("Elemento eliminado: " + cola.desencolar());

        System.out.println("Cola despues de eliminar:");
        cola.mostrar();
    }
}