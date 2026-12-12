/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lvpmgje.grafo_fx.estructurasnoLineales.arboles;

public class PruebaArbol {

    public static void main(String[] args) {

        ArbolBinario arbol = new ArbolBinario();

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);

        System.out.println("RECORRIDO INORDEN:");
        System.out.println(arbol.inorden());

        System.out.println("RECORRIDO PREORDEN:");
        System.out.println(arbol.preorden());

        System.out.println("RECORRIDO POSTORDEN:");
        System.out.println(arbol.postorden());

        System.out.println("BUSCAR 40:");
        System.out.println(arbol.buscar(40));

        System.out.println("BUSCAR 90:");
        System.out.println(arbol.buscar(90));
    }
}