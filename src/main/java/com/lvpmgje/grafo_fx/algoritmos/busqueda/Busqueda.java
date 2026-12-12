/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.algoritmos.busqueda;

import java.util.Arrays;

public class Busqueda {

    // Busca un dato revisando cada elemento
    public int busquedaSecuencial(int[] datos, int buscado) {

        for (int i = 0; i < datos.length; i++) {

            if (datos[i] == buscado) {
                return i;
            }
        }

        return -1;
    }

    // Busca un dato mediante divisiones del arreglo
    public int busquedaBinaria(int[] datos, int buscado) {

        int[] arreglo = Arrays.copyOf(datos, datos.length);

        Arrays.sort(arreglo);

        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == buscado) {
                return medio;
            }

            if (buscado < arreglo[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return -1;
    }
}
