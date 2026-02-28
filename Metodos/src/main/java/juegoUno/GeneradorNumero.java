/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juegoUno;
import java.util.Random;

/**
 *
 * @author andy
 */
public class GeneradorNumero {
    private Random random;
    
    public GeneradorNumero() {
        this.random = new Random();
    }
    
    public int generarNumero(int minimo, int maximo) {
        return random.nextInt(maximo - minimo + 1) + minimo;
    }
    
    public int generarNumeroPar(int minimo, int maximo) {
        int numero;
        do {
            numero = generarNumero(minimo, maximo);
        } while (numero % 2 != 0);
        return numero;
    }
    
    public int generarNumeroImpar(int minimo, int maximo) {
        int numero;
        do {
            numero = generarNumero(minimo, maximo);
        } while (numero % 2 == 0);
        return numero;
    }
}
