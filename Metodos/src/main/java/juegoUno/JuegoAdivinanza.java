/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juegoUno;
import java.util.Scanner;
import jugador.Jugador;

/**
 *
 * @author andy
 */
public class JuegoAdivinanza {
    private Jugador jugador;
    private GeneradorNumero generador;
    private ValidarEntrada validador;
    private Scanner scanner;
    private int numeroSecreto;
    private int intentosMaximos;
    private int intentosRealizados;
    
    public JuegoAdivinanza() {
        this.jugador = new Jugador();
        this.generador = new GeneradorNumero();
        this.validador = new ValidarEntrada();
        this.scanner = new Scanner(System.in);
        this.intentosMaximos = 5;
        this.intentosRealizados = 0;
    }
    
    public void iniciar() {
        System.out.println("=== JUEGO DE ADIVINANZA ===");
        System.out.println("Adivina el número secreto entre 1 y 100");
        System.out.println("Tienes " + intentosMaximos + " intentos\n");
        
        this.numeroSecreto = generador.generarNumero(1, 100);
        jugador.pedirNombre();
        
        jugar();
    }
    
    private void jugar() {
        while (intentosRealizados < intentosMaximos) {
            int intento = jugador.hacerIntento(scanner);
            
            if (!validador.esNumeroValido(intento, 1, 100)) {
                System.out.println("Número inválido. Debe ser entre 1 y 100\n");
                continue;
            }
            
            intentosRealizados++;
            
            if (verificarIntento(intento)) {
                System.out.println("\n¡FELICIDADES " + jugador.getNombre() + "! ¡Has adivinado!");
                System.out.println("Número secreto: " + numeroSecreto);
                System.out.println("Intentos realizados: " + intentosRealizados);
                break;
            }
            
            if (intentosRealizados == intentosMaximos) {
                System.out.println("\n¡Has perdido " + jugador.getNombre() + "!");
                System.out.println("El número secreto era: " + numeroSecreto);
            }
        }
        
        jugador.mostrarEstadisticas();
        preguntarRevancha();
    }
    
    private boolean verificarIntento(int intento) {
        if (intento < numeroSecreto) {
            System.out.println("El número secreto es MAYOR que " + intento);
            System.out.println("Intentos restantes: " + (intentosMaximos - intentosRealizados) + "\n");
            return false;
        } else if (intento > numeroSecreto) {
            System.out.println("El número secreto es MENOR que " + intento);
            System.out.println("Intentos restantes: " + (intentosMaximos - intentosRealizados) + "\n");
            return false;
        }
        
        jugador.registrarVictoria(intentosRealizados);
        return true;
    }
    
    private void preguntarRevancha() {
        System.out.print("\n¿Quieres jugar otra vez? (s/n): ");
        String respuesta = scanner.next().toLowerCase();
        
        if (respuesta.equals("s")) {
            intentosRealizados = 0;
            numeroSecreto = generador.generarNumero(1, 100);
            System.out.println("\n--- NUEVA PARTIDA ---\n");
            jugar();
        } else {
            System.out.println("\n¡Gracias por jugar " + jugador.getNombre() + "!");
            scanner.close();
        }
    }
}
