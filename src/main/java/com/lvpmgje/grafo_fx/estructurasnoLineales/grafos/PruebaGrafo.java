/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructurasnoLineales.grafos;

public class PruebaGrafo {

    public static void main(String[] args) {

        Grafo grafo = new Grafo(4);

        // Agregar conexiones
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 3);

        System.out.println("MATRIZ DE ADYACENCIA:");
        System.out.println(grafo.mostrarMatriz());

        System.out.println("Existe conexion entre 0 y 1?");
        System.out.println(grafo.existeArista(0, 1));

        System.out.println("Existe conexion entre 0 y 3?");
        System.out.println(grafo.existeArista(0, 3));
    }
}
