/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructuraslineales.colas;

import com.lvpmgje.grafo_fx.estructuraslineales.listas.Nodo;

public class Cola {

    Nodo frente;
    Nodo finalCola;

    // Constructor
    public Cola() {
        frente = null;
        finalCola = null;
    }

    // Comprobar si la cola esta vacia
    public boolean estaVacia() {
        return frente == null;
    }

    // Agregar un elemento al final
    public void encolar(int dato) {

        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            frente = nuevo;
            finalCola = nuevo;
        } else {
            finalCola.siguiente = nuevo;
            finalCola = nuevo;
        }
    }

    // Eliminar el primer elemento
    public Integer desencolar() {

        if (estaVacia()) {
            return null;
        }

        int dato = frente.dato;

        frente = frente.siguiente;

        if (frente == null) {
            finalCola = null;
        }

        return dato;
    }

    // Mostrar los elementos
    public void mostrar() {

        Nodo actual = frente;

        if (estaVacia()) {
            System.out.println("La cola esta vacia.");
            return;
        }

        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }

        System.out.println("null");
    }

    // Obtener los elementos para JavaFX
    public String obtenerElementos() {

        Nodo actual = frente;
        StringBuilder resultado = new StringBuilder();

        while (actual != null) {
            resultado.append(actual.dato).append(" -> ");
            actual = actual.siguiente;
        }

        if (resultado.length() == 0) {
            return "Cola vacia";
        }

        return resultado.append("null").toString();
    }
}
