/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructuraslineales.pilas;

public class PruebaPila {

    public static void main(String[] args) {

        Pila pila = new Pila();

        pila.apilar(10);
        pila.apilar(20);
        pila.apilar(30);

        System.out.println("Pila inicial:");
        System.out.println(pila.obtenerElementos());

        System.out.println("Elemento retirado: " + pila.desapilar());

        System.out.println("Pila despues de retirar:");
        System.out.println(pila.obtenerElementos());

        System.out.println("Cima actual: " + pila.consultarCima());
    }
}
