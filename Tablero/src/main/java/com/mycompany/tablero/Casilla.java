/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tablero;

/**
 *
 * @author andy
 */
public class Casilla {
    private char tipo;

    private static final String VERDE = "\u001B[32m";
    private static final String AZUL = "\u001B[34m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String RESET = "\u001B[0m";

    public Casilla(char tipo) {
        this.tipo = tipo;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    // Método para obtener el carácter con su color correspondiente
    @Override
    public String toString() {
        switch (tipo) {
            case 'A': return VERDE + "A" + RESET;
            case 'R': return AZUL + "R" + RESET;
            case 'J': return AMARILLO + "J" + RESET;
            default:  return "."; // Tierra/Vacío
        }
    }
}

