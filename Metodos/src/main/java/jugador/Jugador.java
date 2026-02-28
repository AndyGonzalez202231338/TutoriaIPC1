/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jugador;

import java.util.Scanner;

/**
 *
 * @author andy
 */
public class Jugador {
    private String nombre;
    private int partidasGanadas;
    private int partidasPerdidas;
    private int mejorPuntuacion;
    
    public Jugador() {
        this.partidasGanadas = 0;
        this.partidasPerdidas = 0;
        this.mejorPuntuacion = Integer.MAX_VALUE;
    }
    
    public void pedirNombre() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        this.nombre = scanner.nextLine();
        System.out.println("¡Bienvenido " + nombre + "!\n");
    }
    
    public int hacerIntento(Scanner scanner) {
        System.out.print("Adivina el número: ");
        return scanner.nextInt();
    }
    
    public void registrarVictoria(int intentosRealizados) {
        partidasGanadas++;
        if (intentosRealizados < mejorPuntuacion) {
            mejorPuntuacion = intentosRealizados;
        }
    }
    
    public void registrarDerrota() {
        partidasPerdidas++;
    }
    
    public void mostrarEstadisticas() {
        System.out.println("\n=== ESTADÍSTICAS DE " + nombre.toUpperCase() + " ===");
        System.out.println("Partidas ganadas: " + partidasGanadas);
        System.out.println("Partidas perdidas: " + partidasPerdidas);
        if (mejorPuntuacion != Integer.MAX_VALUE) {
            System.out.println("Mejor puntuación: " + mejorPuntuacion + " intentos");
        } else {
            System.out.println("Mejor puntuación: Aún sin victorias");
        }
        System.out.println("================================");
    }
    
    public String getNombre() {
        return nombre;
    }
}