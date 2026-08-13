/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Aula1;

import utils.Entrada;

/**
 *
 * @author LUCAS.BARRONIO
 */
public class Ex04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int numero;

        numero = Entrada.leiaInt("Digite o número inteiro.");

        if (numero == 0) {
            System.out.println("Zero. Número neutro.");
            System.exit(0);
        }

        int paridade = numero % 2;
        if (paridade == 1) {
            System.out.println("Impar");
        } else {
            System.out.println("Par");
        }
        System.exit(0);
    }
}
