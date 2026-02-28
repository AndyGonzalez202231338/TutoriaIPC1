/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matrices;

import java.util.Scanner;

/**
 *
 * @author andy
 */
public class GestionNotas {

    public static void main(String[] args) {
        GestionNotas gn = new GestionNotas();
        gn.inicio();
    }
    
    private void inicio(){
        // Matriz de 3 estudiantes x 3 materias
        int[][] notas = new int[3][3];
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE CALIFICACIONES ---");
            System.out.println("1. Llenar todas las notas");
            System.out.println("2. Editar una nota específica");
            System.out.println("3. Borrar una nota (poner a 0)");
            System.out.println("4. Ver matriz de notas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            Scanner sc = new Scanner(System.in);
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: llenarMatriz(notas); break;
                case 2: editarNota(notas); break;
                case 3: borrarNota(notas); break;
                case 4: mostrarMatriz(notas); break;
            }
        } while (opcion != 5);
    }

    private void llenarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Nota Estudiante " + i + " - Materia " + j + ": ");
                Scanner sc = new Scanner(System.in);
                matriz[i][j] = sc.nextInt();
            }
        }
    }

    private void editarNota(int[][] matriz) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese índice de Estudiante (0-2): ");
        int f = sc.nextInt();
        System.out.print("Ingrese índice de Materia (0-2): ");
        int c = sc.nextInt();
        
        if (validarIndices(matriz, f, c)) {
            System.out.print("Ingrese la nueva nota: ");
            matriz[f][c] = sc.nextInt();
            System.out.println("Nota actualizada con éxito.");
        }
    }

    private void borrarNota(int[][] matriz) {
        System.out.print("Ingrese fila a borrar: ");
        Scanner sc = new Scanner(System.in);
        int f = sc.nextInt();
        System.out.print("Ingrese columna a borrar: ");
        int c = sc.nextInt();

        if (validarIndices(matriz, f, c)) {
            matriz[f][c] = 0;
            System.out.println("Nota eliminada.");
        }
    }

    private static void mostrarMatriz(int[][] matriz) {
        System.out.println("\n--- MATRIZ ACTUAL ---");
        for (int[] fila : matriz) {
            for (int nota : fila) {
                System.out.print(nota + "\t");
            }
            System.out.println();
        }
    }

    private boolean validarIndices(int[][] matriz, int f, int c) {
        if (f >= 0 && f < matriz.length && c >= 0 && c < matriz[0].length) {
            return true;
        } else {
            System.out.println("Error: Índices fuera de rango.");
            return false;
        }
    }
}
