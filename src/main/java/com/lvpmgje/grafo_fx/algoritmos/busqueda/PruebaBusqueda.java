/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.algoritmos.busqueda;

import java.util.Arrays;

public class PruebaBusqueda {

    public static void main(String[] args) {

        Busqueda busqueda = new Busqueda();

        int[] numeros = {8, 3, 5, 1, 9};

        int buscado = 5;

        System.out.println("ARREGLO ORIGINAL:");
        System.out.println(Arrays.toString(numeros));

        int resultadoSecuencial =
                busqueda.busquedaSecuencial(numeros, buscado);

        System.out.println("\nBUSQUEDA SECUENCIAL:");
        System.out.println("Numero encontrado en posicion: "
                + resultadoSecuencial);

        int resultadoBinario =
                busqueda.busquedaBinaria(numeros, buscado);

        System.out.println("\nBUSQUEDA BINARIA:");
        System.out.println("Numero encontrado en posicion: "
                + resultadoBinario);
    }
}
