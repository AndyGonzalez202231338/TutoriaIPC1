/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tablero;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author andy
 */
public class Tablero {

    private static Scanner sc = new Scanner(System.in);
    private static Random rand = new Random();

    public static void main(String[] args) {
        System.out.print("Ingrese número de filas: ");
        int filas = sc.nextInt();
        System.out.print("Ingrese número de columnas: ");
        int columnas = sc.nextInt();

        Casilla[][] tablero = new Casilla[filas][columnas];

        // Ejecución por métodos
        inicializarTablero(tablero);
        colocarElementoAleatorio(tablero, 'J', 1); // 1 Jugador
        colocarElementoAleatorio(tablero, 'A', 5); // 5 Árboles
        colocarElementoAleatorio(tablero, 'R', 3); // 3 Ríos

        dibujarTablero(tablero);
    }

    public static void inicializarTablero(Casilla[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                tablero[i][j] = new Casilla('.');
            }
        }
    }

    public static void colocarElementoAleatorio(Casilla[][] tablero, char tipo, int cantidad) {
        int filas = tablero.length;
        int columnas = tablero[0].length;
        int contador = 0;

        // Validar que no intentemos poner más elementos de los que caben
        if (cantidad > (filas * columnas)) {
            return;
        }

        while (contador < cantidad) {
            int f = rand.nextInt(filas);
            int c = rand.nextInt(columnas);

            // Solo colocar si la casilla está marcada como vacía '.'
            if (tablero[f][c].getTipo() == '.') {
                tablero[f][c].setTipo(tipo);
                contador++;
            }
        }
    }

    public static void dibujarTablero(Casilla[][] tablero) {
        System.out.println("\n=== TABLERO DE AVENTURA ===");
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " "); // Llama automáticamente al toString()
            }
            System.out.println();
        }
    }
}
