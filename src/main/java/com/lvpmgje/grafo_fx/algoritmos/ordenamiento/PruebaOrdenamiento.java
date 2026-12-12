/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.algoritmos.ordenamiento;

import java.util.Arrays;

public class PruebaOrdenamiento {

    public static void main(String[] args) {

        Ordenamiento ordenamiento = new Ordenamiento();

        int[] numeros = {8, 3, 5, 1, 9};

        System.out.println("ARREGLO ORIGINAL:");
        System.out.println(Arrays.toString(numeros));

        System.out.println("\nORDENAMIENTO BURBUJA:");
        System.out.println(Arrays.toString(
                ordenamiento.burbuja(numeros)));

        System.out.println("\nORDENAMIENTO SELECCION:");
        System.out.println(Arrays.toString(
                ordenamiento.seleccion(numeros)));

        System.out.println("\nORDENAMIENTO INSERCION:");
        System.out.println(Arrays.toString(
                ordenamiento.insercion(numeros)));
    }
}
