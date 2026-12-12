/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lvpmgje.grafo_fx.estructuraslineales.listas;

public class ListaSimple {

    Nodo cabeza;

    public ListaSimple() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void insertar(int dato) {

        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public void mostrar() {

        Nodo actual = cabeza;

        if (actual == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }

        System.out.println("null");
    }

    // Buscar un elemento
    public boolean buscar(int dato) {

        Nodo actual = cabeza;

        while (actual != null) {

            if (actual.dato == dato) {
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    // Eliminar un elemento
    public boolean eliminar(int dato) {

        if (cabeza == null) {
            return false;
        }

        if (cabeza.dato == dato) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo actual = cabeza;

        while (actual.siguiente != null) {

            if (actual.siguiente.dato == dato) {
                actual.siguiente = actual.siguiente.siguiente;
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    public String obtenerElementos() {

        Nodo actual = cabeza;
        String resultado = "";

        while (actual != null) {
            resultado += actual.dato + " -> ";
            actual = actual.siguiente;
        }

        if (resultado.isEmpty()) {
            return "Lista vacia";
        }

        return resultado + "null";
    }
}
