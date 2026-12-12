/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.algoritmos.ordenamiento;

import java.util.Arrays;

public class Ordenamiento {

    // Metodo burbuja
    public int[] burbuja(int[] datos) {

        int[] arreglo = Arrays.copyOf(datos, datos.length);

        for (int i = 0; i < arreglo.length - 1; i++) {

            for (int j = 0; j < arreglo.length - 1 - i; j++) {

                if (arreglo[j] > arreglo[j + 1]) {

                    int auxiliar = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = auxiliar;
                }
            }
        }

        return arreglo;
    }

    // Metodo seleccion
    public int[] seleccion(int[] datos) {

        int[] arreglo = Arrays.copyOf(datos, datos.length);

        for (int i = 0; i < arreglo.length - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < arreglo.length; j++) {

                if (arreglo[j] < arreglo[menor]) {
                    menor = j;
                }
            }

            int auxiliar = arreglo[i];
            arreglo[i] = arreglo[menor];
            arreglo[menor] = auxiliar;
        }

        return arreglo;
    }

    // Metodo insercion
    public int[] insercion(int[] datos) {

        int[] arreglo = Arrays.copyOf(datos, datos.length);

        for (int i = 1; i < arreglo.length; i++) {

            int actual = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > actual) {

                arreglo[j + 1] = arreglo[j];
                j--;
            }

            arreglo[j + 1] = actual;
        }

        return arreglo;
    }
}
