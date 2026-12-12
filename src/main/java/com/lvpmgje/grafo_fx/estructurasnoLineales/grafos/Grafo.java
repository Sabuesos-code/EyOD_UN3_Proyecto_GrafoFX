/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lvpmgje.grafo_fx.estructurasnoLineales.grafos;

public class Grafo {

    private int[][] matriz;
    private int vertices;

    public Grafo(int vertices) {
        this.vertices = vertices;
        matriz = new int[vertices][vertices];
    }

    // Agregar una conexion entre dos vertices
    public void agregarArista(int origen, int destino) {

        if (origen >= 0 && origen < vertices
                && destino >= 0 && destino < vertices) {

            matriz[origen][destino] = 1;
            matriz[destino][origen] = 1;
        }
    }

    // Consultar si existe una conexion
    public boolean existeArista(int origen, int destino) {

        if (origen < 0 || origen >= vertices
                || destino < 0 || destino >= vertices) {
            return false;
        }

        return matriz[origen][destino] == 1;
    }

    // Mostrar la matriz de adyacencia
    public String mostrarMatriz() {

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                resultado.append(matriz[i][j]).append("   ");
            }

            resultado.append("\n");
        }

        return resultado.toString();
    }

    public int getVertices() {
        return vertices;
    }
}
