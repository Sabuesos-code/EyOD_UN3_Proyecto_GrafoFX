/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructuraslineales.listas;

public class PruebaLista {

    public static void main(String[] args) {

        ListaSimple lista = new ListaSimple();

        lista.insertar(10);
        lista.insertar(20);
        lista.insertar(30);

        System.out.println("Lista inicial:");
        lista.mostrar();

        System.out.println("Buscar 20: " + lista.buscar(20));

        lista.eliminar(20);

        System.out.println("Lista despues de eliminar 20:");
        lista.mostrar();

        System.out.println("¿La lista esta vacia?: " + lista.estaVacia());
    }
}
