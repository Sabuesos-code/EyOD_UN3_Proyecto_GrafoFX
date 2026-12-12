/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lvpmgje.grafo_fx.estructurasnoLineales.arboles;

public class ArbolBinario {

    private NodoArbol raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // Insertar un dato en el arbol
    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    private NodoArbol insertarRecursivo(NodoArbol actual, int dato) {

        if (actual == null) {
            return new NodoArbol(dato);
        }

        if (dato < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        }

        return actual;
    }

    // Buscar un dato
    public boolean buscar(int dato) {
        return buscarRecursivo(raiz, dato);
    }

    private boolean buscarRecursivo(NodoArbol actual, int dato) {

        if (actual == null) {
            return false;
        }

        if (dato == actual.dato) {
            return true;
        }

        if (dato < actual.dato) {
            return buscarRecursivo(actual.izquierdo, dato);
        }

        return buscarRecursivo(actual.derecho, dato);
    }

    // Recorrido Inorden
    public String inorden() {
        StringBuilder resultado = new StringBuilder();
        inordenRecursivo(raiz, resultado);
        return resultado.toString();
    }

    private void inordenRecursivo(NodoArbol actual, StringBuilder resultado) {

        if (actual != null) {
            inordenRecursivo(actual.izquierdo, resultado);
            resultado.append(actual.dato).append(" ");
            inordenRecursivo(actual.derecho, resultado);
        }
    }

    // Recorrido Preorden
    public String preorden() {
        StringBuilder resultado = new StringBuilder();
        preordenRecursivo(raiz, resultado);
        return resultado.toString();
    }

    private void preordenRecursivo(NodoArbol actual, StringBuilder resultado) {

        if (actual != null) {
            resultado.append(actual.dato).append(" ");
            preordenRecursivo(actual.izquierdo, resultado);
            preordenRecursivo(actual.derecho, resultado);
        }
    }

    // Recorrido Postorden
    public String postorden() {
        StringBuilder resultado = new StringBuilder();
        postordenRecursivo(raiz, resultado);
        return resultado.toString();
    }

    private void postordenRecursivo(NodoArbol actual, StringBuilder resultado) {

        if (actual != null) {
            postordenRecursivo(actual.izquierdo, resultado);
            postordenRecursivo(actual.derecho, resultado);
            resultado.append(actual.dato).append(" ");
        }
    }
}