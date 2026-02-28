/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menu;

import java.util.Scanner;
import juegoUno.JuegoAdivinanza;

/**
 *
 * @author andy
 */
public class Menu {

    public void mostrarMenu() {
        System.out.println("======Menu Publico======");
        mostrarMenuPrivado(); //si existe el acceso ya que estan en la misma clase(objeto)
    }

    private void mostrarMenuPrivado() {
        int x;
        System.out.println("======= Menu privado=======");
        System.out.println("Ingrese numero 1 para ingresar al juego");
        Scanner escanner = new Scanner(System.in);
        x = escanner.nextInt();

        if (x == 1) {
            JuegoAdivinanza juegoUno = new JuegoAdivinanza();
            juegoUno.iniciar();
        }
    }
}
