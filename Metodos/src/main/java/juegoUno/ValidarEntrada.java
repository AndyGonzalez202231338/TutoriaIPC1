/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juegoUno;

/**
 *
 * @author andy
 */
public class ValidarEntrada {
    
    public boolean esNumeroValido(int numero, int minimo, int maximo) {
        return numero >= minimo && numero <= maximo;
    }
    
    public boolean esNumeroPositivo(int numero) {
        return numero > 0;
    }
    
    public boolean esPar(int numero) {
        return numero % 2 == 0;
    }
    
    public boolean esImpar(int numero) {
        return numero % 2 != 0;
    }
    
    public String darPista(int numeroSecreto, int intento) {
        if (intento < numeroSecreto) {
            return "mayor";
        } else if (intento > numeroSecreto) {
            return "menor";
        }
        return "igual";
    }
}
