/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructuraslineales.pilas;

import com.lvpmgje.grafo_fx.estructuraslineales.listas.Nodo;

public class Pila {

    private Nodo cima;

    public Pila() {
        cima = null;
    }

    // Verificar si la pila esta vacia
    public boolean estaVacia() {
        return cima == null;
    }

    // Agregar un elemento a la pila
    public void apilar(int dato) {

        Nodo nuevo = new Nodo(dato);

        nuevo.siguiente = cima;

        cima = nuevo;
    }

    // Retirar el ultimo elemento agregado
    public Integer desapilar() {

        if (estaVacia()) {
            return null;
        }

        int dato = cima.dato;

        cima = cima.siguiente;

        return dato;
    }

    // Consultar el elemento que esta en la cima
    public Integer consultarCima() {

        if (estaVacia()) {
            return null;
        }

        return cima.dato;
    }

    // Obtener los elementos de la pila
    public String obtenerElementos() {

        Nodo actual = cima;

        StringBuilder resultado = new StringBuilder();

        while (actual != null) {

            resultado.append(actual.dato).append(" -> ");

            actual = actual.siguiente;
        }

        if (resultado.length() == 0) {
            return "Pila vacia";
        }

        return resultado.append("null").toString();
    }
}
